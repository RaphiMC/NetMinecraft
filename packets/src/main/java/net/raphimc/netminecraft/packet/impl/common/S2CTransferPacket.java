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
package net.raphimc.netminecraft.packet.impl.common;

import io.netty.buffer.ByteBuf;
import net.raphimc.netminecraft.constants.MCVersion;
import net.raphimc.netminecraft.packet.Packet;
import net.raphimc.netminecraft.packet.PacketTypes;

import java.util.HashMap;
import java.util.Map;

public abstract class S2CTransferPacket implements Packet {

    public String host;
    public int port;
    public Map<String, String> properties = new HashMap<>();

    public S2CTransferPacket() {
    }

    public S2CTransferPacket(final String host, final int port) {
        this.host = host;
        this.port = port;
    }

    @Override
    public void read(final ByteBuf byteBuf, final int protocolVersion) {
        this.host = PacketTypes.readString(byteBuf, Short.MAX_VALUE);
        this.port = PacketTypes.readVarInt(byteBuf);
        if (protocolVersion >= MCVersion.v26_4) {
            final int count = PacketTypes.readVarInt(byteBuf);
            this.properties = new HashMap<>();
            for (int i = 0; i < count; i++) {
                this.properties.put(PacketTypes.readString(byteBuf, Short.MAX_VALUE), PacketTypes.readString(byteBuf, Short.MAX_VALUE));
            }
        }
    }

    @Override
    public void write(final ByteBuf byteBuf, final int protocolVersion) {
        PacketTypes.writeString(byteBuf, this.host);
        PacketTypes.writeVarInt(byteBuf, this.port);
        if (protocolVersion >= MCVersion.v26_4) {
            PacketTypes.writeVarInt(byteBuf, this.properties.size());
            for (final Map.Entry<String, String> property : this.properties.entrySet()) {
                PacketTypes.writeString(byteBuf, property.getKey());
                PacketTypes.writeString(byteBuf, property.getValue());
            }
        }
    }

}
