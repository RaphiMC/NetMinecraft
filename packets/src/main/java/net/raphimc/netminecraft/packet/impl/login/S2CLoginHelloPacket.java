/*
 * This file is part of NetMinecraft - https://github.com/RaphiMC/NetMinecraft
 * Copyright (C) 2022-2027 RK_01/RaphiMC and contributors
 *
 * SPDX-License-Identifier: LGPL-3.0-or-later
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */
package net.raphimc.netminecraft.packet.impl.login;

import io.netty.buffer.ByteBuf;
import net.raphimc.netminecraft.constants.MCVersion;
import net.raphimc.netminecraft.packet.Packet;
import net.raphimc.netminecraft.packet.PacketTypes;

public class S2CLoginHelloPacket implements Packet {

    public long salt;
    public String serverId;
    public byte[] publicKey;
    public byte[] nonce;

    public boolean authenticate;

    public S2CLoginHelloPacket() {
    }

    public S2CLoginHelloPacket(final String serverId, final byte[] publicKey, final byte[] nonce) {
        this.serverId = serverId;
        this.publicKey = publicKey;
        this.nonce = nonce;
    }

    public S2CLoginHelloPacket(final String serverId, final byte[] publicKey, final byte[] nonce, final boolean authenticate) {
        this(serverId, publicKey, nonce);
        this.authenticate = authenticate;
    }

    public S2CLoginHelloPacket(final long salt, final String serverId, final byte[] publicKey, final boolean authenticate) {
        this(serverId, publicKey, null, authenticate);
        this.salt = salt;
    }

    @Override
    public void read(final ByteBuf byteBuf, final int protocolVersion) {
        if (protocolVersion >= MCVersion.v26_4) {
            this.salt = byteBuf.readLong();
        }
        this.serverId = PacketTypes.readString(byteBuf, 20);
        if (protocolVersion <= MCVersion.v1_7_6) {
            this.publicKey = PacketTypes.readShortByteArray(byteBuf);
            this.nonce = PacketTypes.readShortByteArray(byteBuf);
        } else if (protocolVersion >= MCVersion.v26_4) {
            this.publicKey = PacketTypes.readByteArray(byteBuf, 128);
        } else {
            this.publicKey = PacketTypes.readByteArray(byteBuf);
            this.nonce = PacketTypes.readByteArray(byteBuf);
        }
        if (protocolVersion >= MCVersion.v1_20_5) {
            this.authenticate = byteBuf.readBoolean();
        }
    }

    @Override
    public void write(final ByteBuf byteBuf, final int protocolVersion) {
        if (protocolVersion >= MCVersion.v26_4) {
            byteBuf.writeLong(this.salt);
        }
        PacketTypes.writeString(byteBuf, this.serverId);
        if (protocolVersion <= MCVersion.v1_7_6) {
            PacketTypes.writeShortByteArray(byteBuf, this.publicKey);
            PacketTypes.writeShortByteArray(byteBuf, this.nonce);
        } else if (protocolVersion >= MCVersion.v26_4) {
            PacketTypes.writeByteArray(byteBuf, this.publicKey);
        } else {
            PacketTypes.writeByteArray(byteBuf, this.publicKey);
            PacketTypes.writeByteArray(byteBuf, this.nonce);
        }
        if (protocolVersion >= MCVersion.v1_20_5) {
            byteBuf.writeBoolean(this.authenticate);
        }
    }

}
