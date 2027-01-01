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
package net.raphimc.netminecraft.constants;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static net.raphimc.netminecraft.constants.ConnectionState.*;
import static net.raphimc.netminecraft.constants.MCVersion.*;
import static net.raphimc.netminecraft.constants.PacketDirection.CLIENTBOUND;
import static net.raphimc.netminecraft.constants.PacketDirection.SERVERBOUND;

public enum MCPackets {

    //Handshaking
    //Client -> Server
    C2S_HANDSHAKING_CLIENT_INTENTION(HANDSHAKING, SERVERBOUND, 0x00),


    // Status
    // Client -> Server
    C2S_STATUS_REQUEST(STATUS, SERVERBOUND, 0x00),
    C2S_STATUS_PING_REQUEST(STATUS, SERVERBOUND, 0x01),

    // Server -> Client
    S2C_STATUS_RESPONSE(STATUS, CLIENTBOUND, 0x00),
    S2C_STATUS_PONG_RESPONSE(STATUS, CLIENTBOUND, 0x01),


    // Login
    // Client -> Server
    C2S_LOGIN_HELLO(LOGIN, SERVERBOUND, 0x00),
    C2S_LOGIN_KEY(LOGIN, SERVERBOUND, 0x01),
    C2S_LOGIN_CUSTOM_QUERY_ANSWER(LOGIN, SERVERBOUND, v1_13, 0x02),
    C2S_LOGIN_ACKNOWLEDGED(LOGIN, SERVERBOUND, v1_20_2, 0x03),
    C2S_LOGIN_COOKIE_RESPONSE(LOGIN, SERVERBOUND, v1_20_5, 0x04),
    C2S_LOGIN_OPTIONS_APPLIED(LOGIN, SERVERBOUND, v26_4, 0x05),

    // Server -> Client
    S2C_LOGIN_DISCONNECT(LOGIN, CLIENTBOUND, 0x00),
    S2C_LOGIN_HELLO(LOGIN, CLIENTBOUND, 0x01),
    S2C_LOGIN_GAME_PROFILE(LOGIN, CLIENTBOUND, 0x02),
    S2C_LOGIN_COMPRESSION(LOGIN, CLIENTBOUND, v1_8, 0x03),
    S2C_LOGIN_CUSTOM_QUERY(LOGIN, CLIENTBOUND, v1_13, 0x04),
    S2C_LOGIN_COOKIE_REQUEST(LOGIN, CLIENTBOUND, v1_20_5, 0x05),
    S2C_LOGIN_APPLY_OPTIONS(LOGIN, CLIENTBOUND, v26_4, 0x06),


    // Play
    // Client -> Server
    C2S_ACCEPT_TELEPORTATION(PLAY, SERVERBOUND, v1_9, 0x00),
    C2S_PREPARE_CRAFTING_GRID(PLAY, SERVERBOUND, v1_12, 0x01, v1_12_1, -1),
    C2S_COMMAND_SUGGESTION(PLAY, SERVERBOUND, v1_7_2, 0x14, v1_9, 0x01, v1_12, 0x02, v1_12_1, 0x01, v1_13, 0x05, v1_14, 0x06, v1_19, 0x08, v1_19_1, 0x09, v1_19_3, 0x08, v1_19_4, 0x09, v1_20_2, 0x0A, v1_20_5, 0x0B, v1_21_2, 0x0D, v1_21_6, 0x0E, v26_1, 0x0F),
    C2S_CHAT(PLAY, SERVERBOUND, v1_7_2, 0x01, v1_9, 0x02, v1_12, 0x03, v1_12_1, 0x02, v1_14, 0x03, v1_19, 0x04, v1_19_1, 0x05, v1_20_5, 0x06, v1_21_2, 0x07, v1_21_6, 0x08, v26_1, 0x09),
    C2S_CLIENT_COMMAND(PLAY, SERVERBOUND, v1_7_2, 0x16, v1_9, 0x03, v1_12, 0x04, v1_12_1, 0x03, v1_14, 0x04, v1_19, 0x06, v1_19_1, 0x07, v1_19_3, 0x06, v1_19_4, 0x07, v1_20_2, 0x08, v1_20_5, 0x09, v1_21_2, 0x0A, v1_21_6, 0x0B, v26_1, 0x0C),
    C2S_CLIENT_INFORMATION(PLAY, SERVERBOUND, v1_7_2, 0x15, v1_9, 0x04, v1_12, 0x05, v1_12_1, 0x04, v1_14, 0x05, v1_19, 0x07, v1_19_1, 0x08, v1_19_3, 0x07, v1_19_4, 0x08, v1_20_2, 0x09, v1_20_5, 0x0A, v1_21_2, 0x0C, v1_21_6, 0x0D, v26_1, 0x0E),
    C2S_WINDOW_CONFIRMATION(PLAY, SERVERBOUND, v1_7_2, 0x0F, v1_9, 0x05, v1_12, 0x06, v1_12_1, 0x05, v1_13, 0x06, v1_14, 0x07, v1_17, -1),
    C2S_CONTAINER_BUTTON_CLICK(PLAY, SERVERBOUND, v1_7_2, 0x11, v1_9, 0x06, v1_12, 0x07, v1_12_1, 0x06, v1_13, 0x07, v1_14, 0x08, v1_17, 0x07, v1_19, 0x09, v1_19_1, 0x0A, v1_19_3, 0x09, v1_19_4, 0x0A, v1_20_2, 0x0C, v1_20_5, 0x0D, v1_21_2, 0x0F, v1_21_6, 0x10, v26_1, 0x11),
    C2S_CONTAINER_CLICK(PLAY, SERVERBOUND, v1_7_2, 0x0E, v1_9, 0x07, v1_12, 0x08, v1_12_1, 0x07, v1_13, 0x08, v1_14, 0x09, v1_17, 0x08, v1_19, 0x0A, v1_19_1, 0x0B, v1_19_3, 0x0A, v1_19_4, 0x0B, v1_20_2, 0x0D, v1_20_5, 0x0E, v1_21_2, 0x10, v1_21_6, 0x11, v26_1, 0x12),
    C2S_CONTAINER_CLOSE(PLAY, SERVERBOUND, v1_7_2, 0x0D, v1_9, 0x08, v1_12, 0x09, v1_12_1, 0x08, v1_13, 0x09, v1_14, 0x0A, v1_17, 0x09, v1_19, 0x0B, v1_19_1, 0x0C, v1_19_3, 0x0B, v1_19_4, 0x0C, v1_20_2, 0x0E, v1_20_5, 0x0F, v1_21_2, 0x11, v1_21_6, 0x12, v26_1, 0x13),
    C2S_CUSTOM_PAYLOAD(PLAY, SERVERBOUND, v1_7_2, 0x17, v1_9, 0x09, v1_12, 0x0A, v1_12_1, 0x09, v1_13, 0x0A, v1_14, 0x0B, v1_17, 0x0A, v1_19, 0x0C, v1_19_1, 0x0D, v1_19_3, 0x0C, v1_19_4, 0x0D, v1_20_2, 0x0F, v1_20_3, 0x10, v1_20_5, 0x12, v1_21_2, 0x14, v1_21_6, 0x15, v26_1, 0x16),
    C2S_INTERACT(PLAY, SERVERBOUND, v1_7_2, 0x02, v1_9, 0x0A, v1_12, 0x0B, v1_12_1, 0x0A, v1_13, 0x0D, v1_14, 0x0E, v1_17, 0x0D, v1_19, 0x0F, v1_19_1, 0x10, v1_19_3, 0x0F, v1_19_4, 0x10, v1_20_2, 0x12, v1_20_3, 0x13, v1_20_5, 0x16, v1_21_2, 0x18, v1_21_6, 0x19, v26_1, 0x1A),
    C2S_KEEP_ALIVE(PLAY, SERVERBOUND, v1_7_2, 0x00, v1_9, 0x0B, v1_12, 0x0C, v1_12_1, 0x0B, v1_13, 0x0E, v1_14, 0x0F, v1_16, 0x10, v1_17, 0x0F, v1_19, 0x11, v1_19_1, 0x12, v1_19_3, 0x11, v1_19_4, 0x12, v1_20_2, 0x14, v1_20_3, 0x15, v1_20_5, 0x18, v1_21_2, 0x1A, v1_21_6, 0x1B, v26_1, 0x1C),
    C2S_MOVE_PLAYER_STATUS_ONLY(PLAY, SERVERBOUND, v1_7_2, 0x03, v1_9, 0x0F, v1_12, 0x0D, v1_12_1, 0x0C, v1_13, 0x0F, v1_14, 0x14, v1_16, 0x15, v1_17, 0x14, v1_19, 0x16, v1_19_1, 0x17, v1_19_3, 0x16, v1_19_4, 0x17, v1_20_2, 0x19, v1_20_3, 0x1A, v1_20_5, 0x1D, v1_21_2, 0x1F, v1_21_6, 0x20, v26_1, 0x21),
    C2S_MOVE_PLAYER_POS(PLAY, SERVERBOUND, v1_7_2, 0x04, v1_9, 0x0C, v1_12, 0x0E, v1_12_1, 0x0D, v1_13, 0x10, v1_14, 0x11, v1_16, 0x12, v1_17, 0x11, v1_19, 0x13, v1_19_1, 0x14, v1_19_3, 0x13, v1_19_4, 0x14, v1_20_2, 0x16, v1_20_3, 0x17, v1_20_5, 0x1A, v1_21_2, 0x1C, v1_21_6, 0x1D, v26_1, 0x1E),
    C2S_MOVE_PLAYER_POS_ROT(PLAY, SERVERBOUND, v1_7_2, 0x06, v1_9, 0x0D, v1_12, 0x0F, v1_12_1, 0x0E, v1_13, 0x11, v1_14, 0x12, v1_16, 0x13, v1_17, 0x12, v1_19, 0x14, v1_19_1, 0x15, v1_19_3, 0x14, v1_19_4, 0x15, v1_20_2, 0x17, v1_20_3, 0x18, v1_20_5, 0x1B, v1_21_2, 0x1D, v1_21_6, 0x1E, v26_1, 0x1F),
    C2S_MOVE_PLAYER_ROT(PLAY, SERVERBOUND, v1_7_2, 0x05, v1_9, 0x0E, v1_12, 0x10, v1_12_1, 0x0F, v1_13, 0x12, v1_14, 0x13, v1_16, 0x14, v1_17, 0x13, v1_19, 0x15, v1_19_1, 0x16, v1_19_3, 0x15, v1_19_4, 0x16, v1_20_2, 0x18, v1_20_3, 0x19, v1_20_5, 0x1C, v1_21_2, 0x1E, v1_21_6, 0x1F, v26_1, 0x20),
    C2S_MOVE_VEHICLE(PLAY, SERVERBOUND, v1_9, 0x10, v1_12, 0x11, v1_12_1, 0x10, v1_13, 0x13, v1_14, 0x15, v1_16, 0x16, v1_17, 0x15, v1_19, 0x17, v1_19_1, 0x18, v1_19_3, 0x17, v1_19_4, 0x18, v1_20_2, 0x1A, v1_20_3, 0x1B, v1_20_5, 0x1E, v1_21_2, 0x20, v1_21_6, 0x21, v26_1, 0x22),
    C2S_PADDLE_BOAT(PLAY, SERVERBOUND, v1_9, 0x11, v1_12, 0x12, v1_12_1, 0x11, v1_13, 0x14, v1_14, 0x16, v1_16, 0x17, v1_17, 0x16, v1_19, 0x18, v1_19_1, 0x19, v1_19_3, 0x18, v1_19_4, 0x19, v1_20_2, 0x1B, v1_20_3, 0x1C, v1_20_5, 0x1F, v1_21_2, 0x21, v1_21_6, 0x22, v26_1, 0x23),
    C2S_PLAYER_ABILITIES(PLAY, SERVERBOUND, v1_7_2, 0x13, v1_9, 0x12, v1_12, 0x13, v1_13, 0x17, v1_14, 0x19, v1_16, 0x1A, v1_17, 0x19, v1_19, 0x1B, v1_19_1, 0x1C, v1_19_3, 0x1B, v1_19_4, 0x1C, v1_20_2, 0x1F, v1_20_3, 0x20, v1_20_5, 0x23, v1_21_2, 0x25, v1_21_4, 0x26, v1_21_6, 0x27, v26_1, 0x28),
    C2S_PLAYER_ACTION(PLAY, SERVERBOUND, v1_7_2, 0x07, v1_9, 0x13, v1_12, 0x14, v1_13, 0x18, v1_14, 0x1A, v1_16, 0x1B, v1_17, 0x1A, v1_19, 0x1C, v1_19_1, 0x1D, v1_19_3, 0x1C, v1_19_4, 0x1D, v1_20_2, 0x20, v1_20_3, 0x21, v1_20_5, 0x24, v1_21_2, 0x26, v1_21_4, 0x27, v1_21_6, 0x28, v26_1, 0x29),
    C2S_PLAYER_COMMAND(PLAY, SERVERBOUND, v1_7_2, 0x0B, v1_9, 0x14, v1_12, 0x15, v1_13, 0x19, v1_14, 0x1B, v1_16, 0x1C, v1_17, 0x1B, v1_19, 0x1D, v1_19_1, 0x1E, v1_19_3, 0x1D, v1_19_4, 0x1E, v1_20_2, 0x21, v1_20_3, 0x22, v1_20_5, 0x25, v1_21_2, 0x27, v1_21_4, 0x28, v1_21_6, 0x29, v26_1, 0x2A),
    C2S_PLAYER_INPUT(PLAY, SERVERBOUND, v1_7_2, 0x0C, v1_9, 0x15, v1_12, 0x16, v1_13, 0x1A, v1_14, 0x1C, v1_16, 0x1D, v1_17, 0x1C, v1_19, 0x1E, v1_19_1, 0x1F, v1_19_3, 0x1E, v1_19_4, 0x1F, v1_20_2, 0x22, v1_20_3, 0x23, v1_20_5, 0x26, v1_21_2, 0x28, v1_21_4, 0x29, v1_21_6, 0x2A, v26_1, 0x2B),
    C2S_RECIPE_BOOK_CHANGE_SETTINGS(PLAY, SERVERBOUND, v1_12, 0x17, v1_13, 0x1B, v1_14, 0x1D, v1_16, 0x1E, v1_19, 0x20, v1_19_1, 0x21, v1_20_2, 0x24, v1_20_3, 0x25, v1_20_5, 0x28, v1_21_2, 0x2A, v1_21_4, 0x2C, v1_21_6, 0x2D, v26_1, 0x2E, v26_3, 0x2F),
    C2S_RESOURCE_PACK(PLAY, SERVERBOUND, v1_8, 0x19, v1_9, 0x16, v1_12, 0x18, v1_13, 0x1D, v1_14, 0x1F, v1_16, 0x20, v1_16_2, 0x21, v1_19, 0x23, v1_19_1, 0x24, v1_20_2, 0x27, v1_20_3, 0x28, v1_20_5, 0x2B, v1_21_2, 0x2D, v1_21_4, 0x2F, v1_21_6, 0x30, v26_1, 0x31, v26_3, 0x32),
    C2S_SEEN_ADVANCEMENTS(PLAY, SERVERBOUND, v1_12, 0x19, v1_13, 0x1E, v1_14, 0x20, v1_16, 0x21, v1_16_2, 0x22, v1_19, 0x24, v1_19_1, 0x25, v1_20_2, 0x28, v1_20_3, 0x29, v1_20_5, 0x2C, v1_21_2, 0x2E, v1_21_4, 0x30, v1_21_6, 0x31, v26_1, 0x32, v26_3, 0x33),
    C2S_SET_CARRIED_ITEM(PLAY, SERVERBOUND, v1_7_2, 0x09, v1_9, 0x17, v1_12, 0x1A, v1_13, 0x21, v1_14, 0x23, v1_16, 0x24, v1_16_2, 0x25, v1_19, 0x27, v1_19_1, 0x28, v1_20_2, 0x2B, v1_20_3, 0x2C, v1_20_5, 0x2F, v1_21_2, 0x31, v1_21_4, 0x33, v1_21_6, 0x34, v26_1, 0x35, v26_3, 0x36),
    C2S_SET_CREATIVE_MODE_SLOT(PLAY, SERVERBOUND, v1_7_2, 0x10, v1_9, 0x18, v1_12, 0x1B, v1_13, 0x24, v1_14, 0x26, v1_16, 0x27, v1_16_2, 0x28, v1_19, 0x2A, v1_19_1, 0x2B, v1_20_2, 0x2E, v1_20_3, 0x2F, v1_20_5, 0x32, v1_21_2, 0x34, v1_21_4, 0x36, v1_21_6, 0x37, v26_1, 0x38, v26_3, 0x39),
    C2S_SIGN_UPDATE(PLAY, SERVERBOUND, v1_7_2, 0x12, v1_9, 0x19, v1_12, 0x1C, v1_13, 0x26, v1_14, 0x29, v1_16, 0x2A, v1_16_2, 0x2B, v1_19, 0x2D, v1_19_1, 0x2E, v1_20_2, 0x31, v1_20_3, 0x32, v1_20_5, 0x35, v1_21_2, 0x37, v1_21_4, 0x39, v1_21_5, 0x3A, v1_21_6, 0x3B, v26_1, 0x3D, v26_3, 0x3E),
    C2S_PUNCH(PLAY, SERVERBOUND, v1_7_2, 0x0A, v1_9, 0x1A, v1_12, 0x1D, v1_13, 0x27, v1_14, 0x2A, v1_16, 0x2B, v1_16_2, 0x2C, v1_19, 0x2E, v1_19_1, 0x2F, v1_20_2, 0x32, v1_20_3, 0x33, v1_20_5, 0x36, v1_21_2, 0x38, v1_21_4, 0x3A, v1_21_5, 0x3B, v1_21_6, 0x3C, v26_1, 0x3F, v26_3, 0x2E),
    C2S_TELEPORT_TO_ENTITY(PLAY, SERVERBOUND, v1_8, 0x18, v1_9, 0x1B, v1_12, 0x1E, v1_13, 0x28, v1_14, 0x2B, v1_16, 0x2C, v1_16_2, 0x2D, v1_19, 0x2F, v1_19_1, 0x30, v1_20_2, 0x33, v1_20_3, 0x34, v1_20_5, 0x37, v1_21_2, 0x39, v1_21_4, 0x3B, v1_21_5, 0x3C, v1_21_6, 0x3D, v26_1, 0x40),
    C2S_USE_ITEM_ON(PLAY, SERVERBOUND, v1_7_2, 0x08, v1_9, 0x1C, v1_12, 0x1F, v1_13, 0x29, v1_14, 0x2C, v1_16, 0x2D, v1_16_2, 0x2E, v1_19, 0x30, v1_19_1, 0x31, v1_20_2, 0x34, v1_20_3, 0x35, v1_20_5, 0x38, v1_21_2, 0x3A, v1_21_4, 0x3C, v1_21_5, 0x3E, v1_21_6, 0x3F, v26_1, 0x42),
    C2S_USE_ITEM(PLAY, SERVERBOUND, v1_9, 0x1D, v1_12, 0x20, v1_13, 0x2A, v1_14, 0x2D, v1_16, 0x2E, v1_16_2, 0x2F, v1_19, 0x31, v1_19_1, 0x32, v1_20_2, 0x35, v1_20_3, 0x36, v1_20_5, 0x39, v1_21_2, 0x3B, v1_21_4, 0x3D, v1_21_5, 0x3F, v1_21_6, 0x40, v26_1, 0x43),
    C2S_PLACE_RECIPE(PLAY, SERVERBOUND, v1_12_1, 0x12, v1_13, 0x16, v1_14, 0x18, v1_16, 0x19, v1_17, 0x18, v1_19, 0x1A, v1_19_1, 0x1B, v1_19_3, 0x1A, v1_19_4, 0x1B, v1_20_2, 0x1E, v1_20_3, 0x1F, v1_20_5, 0x22, v1_21_2, 0x24, v1_21_4, 0x25, v1_21_6, 0x26, v26_1, 0x27),
    C2S_BLOCK_ENTITY_TAG_QUERY(PLAY, SERVERBOUND, v1_13, 0x01, v26_1, 0x02),
    C2S_EDIT_BOOK(PLAY, SERVERBOUND, v1_13, 0x0B, v1_14, 0x0C, v1_17, 0x0B, v1_19, 0x0D, v1_19_1, 0x0E, v1_19_3, 0x0D, v1_19_4, 0x0E, v1_20_2, 0x10, v1_20_3, 0x11, v1_20_5, 0x14, v1_21_2, 0x16, v1_21_6, 0x17, v26_1, 0x18),
    C2S_ENTITY_TAG_QUERY(PLAY, SERVERBOUND, v1_13, 0x0C, v1_14, 0x0D, v1_17, 0x0C, v1_19, 0x0E, v1_19_1, 0x0F, v1_19_3, 0x0E, v1_19_4, 0x0F, v1_20_2, 0x11, v1_20_3, 0x12, v1_20_5, 0x15, v1_21_2, 0x17, v1_21_6, 0x18, v26_1, 0x19),
    C2S_PICK_ITEM(PLAY, SERVERBOUND, v1_13, 0x15, v1_14, 0x17, v1_16, 0x18, v1_17, 0x17, v1_19, 0x19, v1_19_1, 0x1A, v1_19_3, 0x19, v1_19_4, 0x1A, v1_20_2, 0x1C, v1_20_3, 0x1D, v1_20_5, 0x20, v1_21_2, 0x22, v1_21_4, -1),
    C2S_RENAME_ITEM(PLAY, SERVERBOUND, v1_13, 0x1C, v1_14, 0x1E, v1_16, 0x1F, v1_16_2, 0x20, v1_19, 0x22, v1_19_1, 0x23, v1_20_2, 0x26, v1_20_3, 0x27, v1_20_5, 0x2A, v1_21_2, 0x2C, v1_21_4, 0x2E, v1_21_6, 0x2F, v26_1, 0x30, v26_3, 0x31),
    C2S_SELECT_TRADE(PLAY, SERVERBOUND, v1_13, 0x1F, v1_14, 0x21, v1_16, 0x22, v1_16_2, 0x23, v1_19, 0x25, v1_19_1, 0x26, v1_20_2, 0x29, v1_20_3, 0x2A, v1_20_5, 0x2D, v1_21_2, 0x2F, v1_21_4, 0x31, v1_21_6, 0x32, v26_1, 0x33, v26_3, 0x34),
    C2S_SET_BEACON(PLAY, SERVERBOUND, v1_13, 0x20, v1_14, 0x22, v1_16, 0x23, v1_16_2, 0x24, v1_19, 0x26, v1_19_1, 0x27, v1_20_2, 0x2A, v1_20_3, 0x2B, v1_20_5, 0x2E, v1_21_2, 0x30, v1_21_4, 0x32, v1_21_6, 0x33, v26_1, 0x34, v26_3, 0x35),
    C2S_SET_COMMAND_BLOCK(PLAY, SERVERBOUND, v1_13, 0x22, v1_14, 0x24, v1_16, 0x25, v1_16_2, 0x26, v1_19, 0x28, v1_19_1, 0x29, v1_20_2, 0x2C, v1_20_3, 0x2D, v1_20_5, 0x30, v1_21_2, 0x32, v1_21_4, 0x34, v1_21_6, 0x35, v26_1, 0x36, v26_3, 0x37),
    C2S_SET_COMMAND_MINECART(PLAY, SERVERBOUND, v1_13, 0x23, v1_14, 0x25, v1_16, 0x26, v1_16_2, 0x27, v1_19, 0x29, v1_19_1, 0x2A, v1_20_2, 0x2D, v1_20_3, 0x2E, v1_20_5, 0x31, v1_21_2, 0x33, v1_21_4, 0x35, v1_21_6, 0x36, v26_1, 0x37, v26_3, 0x38),
    C2S_SET_STRUCTURE_BLOCK(PLAY, SERVERBOUND, v1_13, 0x25, v1_14, 0x28, v1_16, 0x29, v1_16_2, 0x2A, v1_19, 0x2C, v1_19_1, 0x2D, v1_20_2, 0x30, v1_20_3, 0x31, v1_20_5, 0x34, v1_21_2, 0x36, v1_21_4, 0x38, v1_21_6, 0x39, v26_1, 0x3B, v26_3, 0x3C),
    C2S_CHANGE_DIFFICULTY(PLAY, SERVERBOUND, v1_14, 0x02, v1_21_2, 0x03, v26_1, 0x04),
    C2S_LOCK_DIFFICULTY(PLAY, SERVERBOUND, v1_14, 0x10, v1_16, 0x11, v1_17, 0x10, v1_19, 0x12, v1_19_1, 0x13, v1_19_3, 0x12, v1_19_4, 0x13, v1_20_2, 0x15, v1_20_3, 0x16, v1_20_5, 0x19, v1_21_2, 0x1B, v1_21_6, 0x1C, v26_1, 0x1D),
    C2S_SET_JIGSAW_BLOCK(PLAY, SERVERBOUND, v1_14, 0x27, v1_16, 0x28, v1_16_2, 0x29, v1_19, 0x2B, v1_19_1, 0x2C, v1_20_2, 0x2F, v1_20_3, 0x30, v1_20_5, 0x33, v1_21_2, 0x35, v1_21_4, 0x37, v1_21_6, 0x38, v26_1, 0x3A, v26_3, 0x3B),
    C2S_JIGSAW_GENERATE(PLAY, SERVERBOUND, v1_16, 0x0F, v1_17, 0x0E, v1_19, 0x10, v1_19_1, 0x11, v1_19_3, 0x10, v1_19_4, 0x11, v1_20_2, 0x13, v1_20_3, 0x14, v1_20_5, 0x17, v1_21_2, 0x19, v1_21_6, 0x1A, v26_1, 0x1B),
    C2S_RECIPE_BOOK_SEEN_RECIPE(PLAY, SERVERBOUND, v1_16_2, 0x1F, v1_19, 0x21, v1_19_1, 0x22, v1_20_2, 0x25, v1_20_3, 0x26, v1_20_5, 0x29, v1_21_2, 0x2B, v1_21_4, 0x2D, v1_21_6, 0x2E, v26_1, 0x2F, v26_3, 0x30),
    C2S_PONG(PLAY, SERVERBOUND, v1_17, 0x1D, v1_19, 0x1F, v1_19_1, 0x20, v1_19_3, 0x1F, v1_19_4, 0x20, v1_20_2, 0x23, v1_20_3, 0x24, v1_20_5, 0x27, v1_21_2, 0x29, v1_21_4, 0x2B, v1_21_6, 0x2C, v26_1, 0x2D),
    C2S_CHAT_COMMAND(PLAY, SERVERBOUND, v1_19, 0x03, v1_19_1, 0x04, v1_21_2, 0x05, v1_21_6, 0x06, v26_1, 0x07),
    C2S_CHAT_PREVIEW(PLAY, SERVERBOUND, v1_19, 0x05, v1_19_1, 0x06, v1_19_3, -1),
    C2S_CHAT_ACK(PLAY, SERVERBOUND, v1_19_1, 0x03, v1_21_2, 0x04, v1_21_6, 0x05, v26_1, 0x06),
    C2S_CHAT_SESSION_UPDATE(PLAY, SERVERBOUND, v1_19_3, 0x20, v1_19_4, 0x06, v1_20_5, 0x07, v1_21_2, 0x08, v1_21_6, 0x09, v26_1, 0x0A),
    C2S_CHUNK_BATCH_RECEIVED(PLAY, SERVERBOUND, v1_20_2, 0x07, v1_20_5, 0x08, v1_21_2, 0x09, v1_21_6, 0x0A, v26_1, 0x0B),
    C2S_CONFIGURATION_ACKNOWLEDGED(PLAY, SERVERBOUND, v1_20_2, 0x0B, v1_20_5, 0x0C, v1_21_2, 0x0E, v1_21_6, 0x0F, v26_1, 0x10),
    C2S_PING_REQUEST(PLAY, SERVERBOUND, v1_20_2, 0x1D, v1_20_3, 0x1E, v1_20_5, 0x21, v1_21_2, 0x23, v1_21_4, 0x24, v1_21_6, 0x25, v26_1, 0x26),
    C2S_CONTAINER_SLOT_STATE_CHANGED(PLAY, SERVERBOUND, v1_20_3, 0x0F, v1_20_5, 0x10, v1_21_2, 0x12, v1_21_6, 0x13, v26_1, 0x14),
    C2S_CHAT_COMMAND_SIGNED(PLAY, SERVERBOUND, v1_20_5, 0x05, v1_21_2, 0x06, v1_21_6, 0x07, v26_1, 0x08),
    C2S_COOKIE_RESPONSE(PLAY, SERVERBOUND, v1_20_5, 0x11, v1_21_2, 0x13, v1_21_6, 0x14, v26_1, 0x15),
    C2S_DEBUG_SUBSCRIPTION_REQUEST(PLAY, SERVERBOUND, v1_20_5, 0x13, v1_21_2, 0x15, v1_21_6, 0x16, v26_1, 0x17),
    C2S_BUNDLE_ITEM_SELECTED(PLAY, SERVERBOUND, v1_21_2, 0x02, v26_1, 0x03),
    C2S_CLIENT_TICK_END(PLAY, SERVERBOUND, v1_21_2, 0x0B, v1_21_6, 0x0C, v26_1, 0x0D),
    C2S_PICK_ITEM_FROM_BLOCK(PLAY, SERVERBOUND, v1_21_4, 0x22, v1_21_6, 0x23, v26_1, 0x24),
    C2S_PICK_ITEM_FROM_ENTITY(PLAY, SERVERBOUND, v1_21_4, 0x23, v1_21_6, 0x24, v26_1, 0x25),
    C2S_PLAYER_LOADED(PLAY, SERVERBOUND, v1_21_4, 0x2A, v1_21_6, 0x2B, v26_1, 0x2C),
    C2S_SET_TEST_BLOCK(PLAY, SERVERBOUND, v1_21_5, 0x39, v1_21_6, 0x3A, v26_1, 0x3C, v26_3, 0x3D),
    C2S_TEST_INSTANCE_BLOCK_ACTION(PLAY, SERVERBOUND, v1_21_5, 0x3D, v1_21_6, 0x3E, v26_1, 0x41),
    C2S_CHANGE_GAME_MODE(PLAY, SERVERBOUND, v1_21_6, 0x04, v26_1, 0x05),
    C2S_CUSTOM_CLICK_ACTION(PLAY, SERVERBOUND, v1_21_6, 0x41, v26_1, 0x44),
    C2S_ATTACK(PLAY, SERVERBOUND, v26_1, 0x01),
    C2S_SET_GAME_RULE(PLAY, SERVERBOUND, v26_1, 0x39, v26_3, 0x3A),
    C2S_SPECTATOR_ACTION(PLAY, SERVERBOUND, v26_1, 0x3E, v26_3, 0x3F),

    // Server -> Client
    S2C_KEEP_ALIVE(PLAY, CLIENTBOUND, v1_7_2, 0x00, v1_9, 0x1F, v1_13, 0x21, v1_14, 0x20, v1_15, 0x21, v1_16, 0x20, v1_16_2, 0x1F, v1_17, 0x21, v1_19, 0x1E, v1_19_1, 0x20, v1_19_3, 0x1F, v1_19_4, 0x23, v1_20_2, 0x24, v1_20_5, 0x26, v1_21_2, 0x27, v1_21_5, 0x26, v1_21_9, 0x2B, v26_1, 0x2C, v26_3, 0x2D, v26_4, 0x2E),
    S2C_LOGIN(PLAY, CLIENTBOUND, v1_7_2, 0x01, v1_9, 0x23, v1_13, 0x25, v1_15, 0x26, v1_16, 0x25, v1_16_2, 0x24, v1_17, 0x26, v1_19, 0x23, v1_19_1, 0x25, v1_19_3, 0x24, v1_19_4, 0x28, v1_20_2, 0x29, v1_20_5, 0x2B, v1_21_2, 0x2C, v1_21_5, 0x2B, v1_21_9, 0x30, v26_1, 0x31, v26_3, 0x32, v26_4, 0x33),
    S2C_CHAT_MESSAGE(PLAY, CLIENTBOUND, v1_7_2, 0x02, v1_9, 0x0F, v1_13, 0x0E, v1_15, 0x0F, v1_16, 0x0E, v1_17, 0x0F, v1_19, -1),
    S2C_SET_TIME(PLAY, CLIENTBOUND, v1_7_2, 0x03, v1_9, 0x44, v1_12, 0x46, v1_12_1, 0x47, v1_13, 0x4A, v1_14, 0x4E, v1_15, 0x4F, v1_16, 0x4E, v1_17, 0x58, v1_18, 0x59, v1_19_1, 0x5C, v1_19_3, 0x5A, v1_19_4, 0x5E, v1_20_2, 0x60, v1_20_3, 0x62, v1_20_5, 0x64, v1_21_2, 0x6B, v1_21_5, 0x6A, v1_21_9, 0x6F, v26_1, 0x71, v26_3, 0x73, v26_4, 0x74),
    S2C_SET_EQUIPMENT(PLAY, CLIENTBOUND, v1_7_2, 0x04, v1_9, 0x3C, v1_12, 0x3E, v1_12_1, 0x3F, v1_13, 0x42, v1_14, 0x46, v1_15, 0x47, v1_17, 0x50, v1_19_1, 0x53, v1_19_3, 0x51, v1_19_4, 0x55, v1_20_2, 0x57, v1_20_3, 0x59, v1_20_5, 0x5B, v1_21_2, 0x60, v1_21_5, 0x5F, v1_21_9, 0x64, v26_1, 0x66, v26_3, 0x68, v26_4, 0x69),
    S2C_SET_DEFAULT_SPAWN_POSITION(PLAY, CLIENTBOUND, v1_7_2, 0x05, v1_9, 0x43, v1_12, 0x45, v1_12_1, 0x46, v1_13, 0x49, v1_14, 0x4D, v1_15, 0x4E, v1_16, 0x42, v1_17, 0x4B, v1_19, 0x4A, v1_19_1, 0x4D, v1_19_3, 0x4C, v1_19_4, 0x50, v1_20_2, 0x52, v1_20_3, 0x54, v1_20_5, 0x56, v1_21_2, 0x5B, v1_21_5, 0x5A, v1_21_9, 0x5F, v26_1, 0x61, v26_3, 0x63, v26_4, 0x64),
    S2C_SET_HEALTH(PLAY, CLIENTBOUND, v1_7_2, 0x06, v1_9, 0x3E, v1_12, 0x40, v1_12_1, 0x41, v1_13, 0x44, v1_14, 0x48, v1_15, 0x49, v1_17, 0x52, v1_19_1, 0x55, v1_19_3, 0x53, v1_19_4, 0x57, v1_20_2, 0x59, v1_20_3, 0x5B, v1_20_5, 0x5D, v1_21_2, 0x62, v1_21_5, 0x61, v1_21_9, 0x66, v26_1, 0x68, v26_3, 0x6A, v26_4, 0x6B),
    S2C_RESPAWN(PLAY, CLIENTBOUND, v1_7_2, 0x07, v1_9, 0x33, v1_12, 0x34, v1_12_1, 0x35, v1_13, 0x38, v1_14, 0x3A, v1_15, 0x3B, v1_16, 0x3A, v1_16_2, 0x39, v1_17, 0x3D, v1_19, 0x3B, v1_19_1, 0x3E, v1_19_3, 0x3D, v1_19_4, 0x41, v1_20_2, 0x43, v1_20_3, 0x45, v1_20_5, 0x47, v1_21_2, 0x4C, v1_21_5, 0x4B, v1_21_9, 0x50, v26_1, 0x52, v26_3, 0x54, v26_4, 0x55),
    S2C_PLAYER_POSITION(PLAY, CLIENTBOUND, v1_7_2, 0x08, v1_9, 0x2E, v1_12_1, 0x2F, v1_13, 0x32, v1_14, 0x35, v1_15, 0x36, v1_16, 0x35, v1_16_2, 0x34, v1_17, 0x38, v1_19, 0x36, v1_19_1, 0x39, v1_19_3, 0x38, v1_19_4, 0x3C, v1_20_2, 0x3E, v1_20_5, 0x40, v1_21_2, 0x42, v1_21_5, 0x41, v1_21_9, 0x46, v26_1, 0x48, v26_3, 0x49, v26_4, 0x4A),
    S2C_SET_HELD_SLOT(PLAY, CLIENTBOUND, v1_7_2, 0x09, v1_9, 0x37, v1_12, 0x39, v1_12_1, 0x3A, v1_13, 0x3D, v1_14, 0x3F, v1_15, 0x40, v1_16, 0x3F, v1_17, 0x48, v1_19, 0x47, v1_19_1, 0x4A, v1_19_3, 0x49, v1_19_4, 0x4D, v1_20_2, 0x4F, v1_20_3, 0x51, v1_20_5, 0x53, v1_21_2, 0x63, v1_21_5, 0x62, v1_21_9, 0x67, v26_1, 0x69, v26_3, 0x6B, v26_4, 0x6C),
    S2C_USE_BED(PLAY, CLIENTBOUND, v1_7_2, 0x0A, v1_9, 0x2F, v1_12_1, 0x30, v1_13, 0x33, v1_14, -1),
    S2C_ANIMATE(PLAY, CLIENTBOUND, v1_7_2, 0x0B, v1_9, 0x06, v1_16, 0x05, v1_17, 0x06, v1_19, 0x03, v1_19_4, 0x04, v1_20_2, 0x03, v1_21_5, 0x02, v26_4, 0x03),
    S2C_SPAWN_PLAYER(PLAY, CLIENTBOUND, v1_7_2, 0x0C, v1_9, 0x05, v1_16, 0x04, v1_19, 0x02, v1_19_4, 0x03, v1_20_2, -1),
    S2C_TAKE_ITEM_ENTITY(PLAY, CLIENTBOUND, v1_7_2, 0x0D, v1_9, 0x49, v1_9_3, 0x48, v1_12, 0x4A, v1_12_1, 0x4B, v1_13, 0x4F, v1_14, 0x55, v1_15, 0x56, v1_16, 0x55, v1_17, 0x60, v1_18, 0x61, v1_19, 0x62, v1_19_1, 0x65, v1_19_3, 0x63, v1_19_4, 0x67, v1_20_2, 0x6A, v1_20_3, 0x6C, v1_20_5, 0x6F, v1_21_2, 0x76, v1_21_5, 0x75, v1_21_9, 0x7A, v26_1, 0x7C, v26_3, 0x7F, v26_4, 0x80),
    S2C_ADD_ENTITY(PLAY, CLIENTBOUND, v1_7_2, 0x0E, v1_9, 0x00, v1_19_4, 0x01),
    S2C_SPAWN_MOB(PLAY, CLIENTBOUND, v1_7_2, 0x0F, v1_9, 0x03, v1_16, 0x02, v1_19, -1),
    S2C_SPAWN_PAINTING(PLAY, CLIENTBOUND, v1_7_2, 0x10, v1_9, 0x04, v1_16, 0x03, v1_19, -1),
    S2C_ADD_EXPERIENCE_ORB(PLAY, CLIENTBOUND, v1_7_2, 0x11, v1_9, 0x01, v1_19_4, 0x02, v1_21_5, -1),
    S2C_SET_ENTITY_MOTION(PLAY, CLIENTBOUND, v1_7_2, 0x12, v1_9, 0x3B, v1_12, 0x3D, v1_12_1, 0x3E, v1_13, 0x41, v1_14, 0x45, v1_15, 0x46, v1_17, 0x4F, v1_19_1, 0x52, v1_19_3, 0x50, v1_19_4, 0x54, v1_20_2, 0x56, v1_20_3, 0x58, v1_20_5, 0x5A, v1_21_2, 0x5F, v1_21_5, 0x5E, v1_21_9, 0x63, v26_1, 0x65, v26_3, 0x67, v26_4, 0x68),
    S2C_REMOVE_ENTITIES(PLAY, CLIENTBOUND, v1_7_2, 0x13, v1_9, 0x30, v1_12, 0x31, v1_12_1, 0x32, v1_13, 0x35, v1_14, 0x37, v1_15, 0x38, v1_16, 0x37, v1_16_2, 0x36, v1_17, 0x3A, v1_19, 0x38, v1_19_1, 0x3B, v1_19_3, 0x3A, v1_19_4, 0x3E, v1_20_2, 0x40, v1_20_5, 0x42, v1_21_2, 0x47, v1_21_5, 0x46, v1_21_9, 0x4B, v26_1, 0x4D, v26_3, 0x4E, v26_4, 0x4F),
    S2C_ENTITY_MOVEMENT(PLAY, CLIENTBOUND, v1_7_2, 0x14, v1_9, 0x28, v1_12, 0x25, v1_13, 0x27, v1_14, 0x2B, v1_15, 0x2C, v1_16, 0x2B, v1_16_2, 0x2A, v1_17, -1),
    S2C_MOVE_ENTITY_POS(PLAY, CLIENTBOUND, v1_7_2, 0x15, v1_9, 0x25, v1_12, 0x26, v1_13, 0x28, v1_15, 0x29, v1_16, 0x28, v1_16_2, 0x27, v1_17, 0x29, v1_19, 0x26, v1_19_1, 0x28, v1_19_3, 0x27, v1_19_4, 0x2B, v1_20_2, 0x2C, v1_20_5, 0x2E, v1_21_2, 0x2F, v1_21_5, 0x2E, v1_21_9, 0x33, v26_1, 0x35, v26_3, 0x36, v26_4, 0x37),
    S2C_MOVE_ENTITY_ROT(PLAY, CLIENTBOUND, v1_7_2, 0x16, v1_9, 0x27, v1_12, 0x28, v1_13, 0x2A, v1_15, 0x2B, v1_16, 0x2A, v1_16_2, 0x29, v1_17, 0x2B, v1_19, 0x28, v1_19_1, 0x2A, v1_19_3, 0x29, v1_19_4, 0x2D, v1_20_2, 0x2E, v1_20_5, 0x30, v1_21_2, 0x32, v1_21_5, 0x31, v1_21_9, 0x36, v26_1, 0x38, v26_3, 0x39, v26_4, 0x3A),
    S2C_MOVE_ENTITY_POS_ROT(PLAY, CLIENTBOUND, v1_7_2, 0x17, v1_9, 0x26, v1_12, 0x27, v1_13, 0x29, v1_15, 0x2A, v1_16, 0x29, v1_16_2, 0x28, v1_17, 0x2A, v1_19, 0x27, v1_19_1, 0x29, v1_19_3, 0x28, v1_19_4, 0x2C, v1_20_2, 0x2D, v1_20_5, 0x2F, v1_21_2, 0x30, v1_21_5, 0x2F, v1_21_9, 0x34, v26_1, 0x36, v26_3, 0x37, v26_4, 0x38),
    S2C_TELEPORT_ENTITY(PLAY, CLIENTBOUND, v1_7_2, 0x18, v1_9, 0x4A, v1_9_3, 0x49, v1_12, 0x4B, v1_12_1, 0x4C, v1_13, 0x50, v1_14, 0x56, v1_15, 0x57, v1_16, 0x56, v1_17, 0x61, v1_18, 0x62, v1_19, 0x63, v1_19_1, 0x66, v1_19_3, 0x64, v1_19_4, 0x68, v1_20_2, 0x6B, v1_20_3, 0x6D, v1_20_5, 0x70, v1_21_2, 0x77, v1_21_5, 0x76, v1_21_9, 0x7B, v26_1, 0x7D, v26_3, 0x80, v26_4, 0x81),
    S2C_ROTATE_HEAD(PLAY, CLIENTBOUND, v1_7_2, 0x19, v1_9, 0x34, v1_12, 0x35, v1_12_1, 0x36, v1_13, 0x39, v1_14, 0x3B, v1_15, 0x3C, v1_16, 0x3B, v1_16_2, 0x3A, v1_17, 0x3E, v1_19, 0x3C, v1_19_1, 0x3F, v1_19_3, 0x3E, v1_19_4, 0x42, v1_20_2, 0x44, v1_20_3, 0x46, v1_20_5, 0x48, v1_21_2, 0x4D, v1_21_5, 0x4C, v1_21_9, 0x51, v26_1, 0x53, v26_3, 0x55, v26_4, 0x56),
    S2C_ENTITY_EVENT(PLAY, CLIENTBOUND, v1_7_2, 0x1A, v1_9, 0x1B, v1_13, 0x1C, v1_14, 0x1B, v1_15, 0x1C, v1_16, 0x1B, v1_16_2, 0x1A, v1_17, 0x1B, v1_19, 0x18, v1_19_1, 0x1A, v1_19_3, 0x19, v1_19_4, 0x1C, v1_20_2, 0x1D, v1_20_5, 0x1F, v1_21_5, 0x1E, v1_21_9, 0x22, v26_4, 0x23),
    S2C_SET_ENTITY_LINK(PLAY, CLIENTBOUND, v1_7_2, 0x1B, v1_9, 0x3A, v1_12, 0x3C, v1_12_1, 0x3D, v1_13, 0x40, v1_14, 0x44, v1_15, 0x45, v1_17, 0x4E, v1_19_1, 0x51, v1_19_3, 0x4F, v1_19_4, 0x53, v1_20_2, 0x55, v1_20_3, 0x57, v1_20_5, 0x59, v1_21_2, 0x5E, v1_21_5, 0x5D, v1_21_9, 0x62, v26_1, 0x64, v26_3, 0x66, v26_4, 0x67),
    S2C_SET_ENTITY_DATA(PLAY, CLIENTBOUND, v1_7_2, 0x1C, v1_9, 0x39, v1_12, 0x3B, v1_12_1, 0x3C, v1_13, 0x3F, v1_14, 0x43, v1_15, 0x44, v1_17, 0x4D, v1_19_1, 0x50, v1_19_3, 0x4E, v1_19_4, 0x52, v1_20_2, 0x54, v1_20_3, 0x56, v1_20_5, 0x58, v1_21_2, 0x5D, v1_21_5, 0x5C, v1_21_9, 0x61, v26_1, 0x63, v26_3, 0x65, v26_4, 0x66),
    S2C_UPDATE_MOB_EFFECT(PLAY, CLIENTBOUND, v1_7_2, 0x1D, v1_9, 0x4C, v1_9_3, 0x4B, v1_12, 0x4E, v1_12_1, 0x4F, v1_13, 0x53, v1_14, 0x59, v1_15, 0x5A, v1_16, 0x59, v1_17, 0x64, v1_18, 0x65, v1_19, 0x66, v1_19_1, 0x69, v1_19_3, 0x68, v1_19_4, 0x6C, v1_20_2, 0x6E, v1_20_3, 0x72, v1_20_5, 0x76, v1_21_2, 0x7D, v1_21_9, 0x82, v26_1, 0x84, v26_3, 0x87, v26_4, 0x88),
    S2C_REMOVE_MOB_EFFECT(PLAY, CLIENTBOUND, v1_7_2, 0x1E, v1_9, 0x31, v1_12, 0x32, v1_12_1, 0x33, v1_13, 0x36, v1_14, 0x38, v1_15, 0x39, v1_16, 0x38, v1_16_2, 0x37, v1_17, 0x3B, v1_19, 0x39, v1_19_1, 0x3C, v1_19_3, 0x3B, v1_19_4, 0x3F, v1_20_2, 0x41, v1_20_5, 0x43, v1_21_2, 0x48, v1_21_5, 0x47, v1_21_9, 0x4C, v26_1, 0x4E, v26_3, 0x4F, v26_4, 0x50),
    S2C_SET_EXPERIENCE(PLAY, CLIENTBOUND, v1_7_2, 0x1F, v1_9, 0x3D, v1_12, 0x3F, v1_12_1, 0x40, v1_13, 0x43, v1_14, 0x47, v1_15, 0x48, v1_17, 0x51, v1_19_1, 0x54, v1_19_3, 0x52, v1_19_4, 0x56, v1_20_2, 0x58, v1_20_3, 0x5A, v1_20_5, 0x5C, v1_21_2, 0x61, v1_21_5, 0x60, v1_21_9, 0x65, v26_1, 0x67, v26_3, 0x69, v26_4, 0x6A),
    S2C_UPDATE_ATTRIBUTES(PLAY, CLIENTBOUND, v1_7_2, 0x20, v1_9, 0x4B, v1_9_3, 0x4A, v1_12, 0x4D, v1_12_1, 0x4E, v1_13, 0x52, v1_14, 0x58, v1_15, 0x59, v1_16, 0x58, v1_17, 0x63, v1_18, 0x64, v1_19, 0x65, v1_19_1, 0x68, v1_19_3, 0x66, v1_19_4, 0x6A, v1_20_2, 0x6D, v1_20_3, 0x71, v1_20_5, 0x75, v1_21_2, 0x7C, v1_21_9, 0x81, v26_1, 0x83, v26_3, 0x86, v26_4, 0x87),
    S2C_LEVEL_CHUNK_WITH_LIGHT(PLAY, CLIENTBOUND, v1_7_2, 0x21, v1_9, 0x20, v1_13, 0x22, v1_14, 0x21, v1_15, 0x22, v1_16, 0x21, v1_16_2, 0x20, v1_17, 0x22, v1_19, 0x1F, v1_19_1, 0x21, v1_19_3, 0x20, v1_19_4, 0x24, v1_20_2, 0x25, v1_20_5, 0x27, v1_21_2, 0x28, v1_21_5, 0x27, v1_21_9, 0x2C, v26_1, 0x2D, v26_3, 0x2E, v26_4, 0x2F),
    S2C_SECTION_BLOCKS_UPDATE(PLAY, CLIENTBOUND, v1_7_2, 0x22, v1_9, 0x10, v1_13, 0x0F, v1_15, 0x10, v1_16, 0x0F, v1_16_2, 0x3B, v1_17, 0x3F, v1_19, 0x3D, v1_19_1, 0x40, v1_19_3, 0x3F, v1_19_4, 0x43, v1_20_2, 0x45, v1_20_3, 0x47, v1_20_5, 0x49, v1_21_2, 0x4E, v1_21_5, 0x4D, v1_21_9, 0x52, v26_1, 0x54, v26_3, 0x56, v26_4, 0x57),
    S2C_BLOCK_UPDATE(PLAY, CLIENTBOUND, v1_7_2, 0x23, v1_9, 0x0B, v1_15, 0x0C, v1_16, 0x0B, v1_17, 0x0C, v1_19, 0x09, v1_19_4, 0x0A, v1_20_2, 0x09, v1_21_5, 0x08, v26_4, 0x09),
    S2C_BLOCK_EVENT(PLAY, CLIENTBOUND, v1_7_2, 0x24, v1_9, 0x0A, v1_15, 0x0B, v1_16, 0x0A, v1_17, 0x0B, v1_19, 0x08, v1_19_4, 0x09, v1_20_2, 0x08, v1_21_5, 0x07, v26_4, 0x08),
    S2C_BLOCK_DESTRUCTION(PLAY, CLIENTBOUND, v1_7_2, 0x25, v1_9, 0x08, v1_15, 0x09, v1_16, 0x08, v1_17, 0x09, v1_19, 0x06, v1_19_4, 0x07, v1_20_2, 0x06, v1_21_5, 0x05, v26_4, 0x06),
    S2C_MAP_BULK_CHUNK(PLAY, CLIENTBOUND, v1_7_2, 0x26, v1_9, -1),
    S2C_EXPLODE(PLAY, CLIENTBOUND, v1_7_2, 0x27, v1_9, 0x1C, v1_13, 0x1E, v1_14, 0x1C, v1_15, 0x1D, v1_16, 0x1C, v1_16_2, 0x1B, v1_17, 0x1C, v1_19, 0x19, v1_19_1, 0x1B, v1_19_3, 0x1A, v1_19_4, 0x1D, v1_20_2, 0x1E, v1_20_5, 0x20, v1_21_2, 0x21, v1_21_5, 0x20, v1_21_9, 0x24, v26_4, 0x25),
    S2C_LEVEL_EVENT(PLAY, CLIENTBOUND, v1_7_2, 0x28, v1_9, 0x21, v1_13, 0x23, v1_14, 0x22, v1_15, 0x23, v1_16, 0x22, v1_16_2, 0x21, v1_17, 0x23, v1_19, 0x20, v1_19_1, 0x22, v1_19_3, 0x21, v1_19_4, 0x25, v1_20_2, 0x26, v1_20_5, 0x28, v1_21_2, 0x29, v1_21_5, 0x28, v1_21_9, 0x2D, v26_1, 0x2E, v26_3, 0x2F, v26_4, 0x30),
    S2C_NAMED_SOUND(PLAY, CLIENTBOUND, v1_7_2, 0x29, v1_9, 0x19, v1_13, 0x1A, v1_14, 0x19, v1_15, 0x1A, v1_16, 0x19, v1_16_2, 0x18, v1_17, 0x19, v1_19, 0x16, v1_19_1, 0x17, v1_19_3, -1),
    S2C_LEVEL_PARTICLES(PLAY, CLIENTBOUND, v1_7_2, 0x2A, v1_9, 0x22, v1_13, 0x24, v1_14, 0x23, v1_15, 0x24, v1_16, 0x23, v1_16_2, 0x22, v1_17, 0x24, v1_19, 0x21, v1_19_1, 0x23, v1_19_3, 0x22, v1_19_4, 0x26, v1_20_2, 0x27, v1_20_5, 0x29, v1_21_2, 0x2A, v1_21_5, 0x29, v1_21_9, 0x2E, v26_1, 0x2F, v26_3, 0x30, v26_4, 0x31),
    S2C_GAME_EVENT(PLAY, CLIENTBOUND, v1_7_2, 0x2B, v1_9, 0x1E, v1_13, 0x20, v1_14, 0x1E, v1_15, 0x1F, v1_16, 0x1E, v1_16_2, 0x1D, v1_17, 0x1E, v1_19, 0x1B, v1_19_1, 0x1D, v1_19_3, 0x1C, v1_19_4, 0x1F, v1_20_2, 0x20, v1_20_5, 0x22, v1_21_2, 0x23, v1_21_5, 0x22, v1_21_9, 0x26, v26_3, 0x27, v26_4, 0x28),
    S2C_SPAWN_GLOBAL_ENTITY(PLAY, CLIENTBOUND, v1_7_2, 0x2C, v1_9, 0x02, v1_16, -1),
    S2C_OPEN_SCREEN(PLAY, CLIENTBOUND, v1_7_2, 0x2D, v1_9, 0x13, v1_13, 0x14, v1_14, 0x2E, v1_15, 0x2F, v1_16, 0x2E, v1_16_2, 0x2D, v1_17, 0x2E, v1_19, 0x2B, v1_19_1, 0x2D, v1_19_3, 0x2C, v1_19_4, 0x30, v1_20_2, 0x31, v1_20_5, 0x33, v1_21_2, 0x35, v1_21_5, 0x34, v1_21_9, 0x39, v26_1, 0x3B, v26_3, 0x3C, v26_4, 0x3D),
    S2C_CONTAINER_CLOSE(PLAY, CLIENTBOUND, v1_7_2, 0x2E, v1_9, 0x12, v1_13, 0x13, v1_15, 0x14, v1_16, 0x13, v1_16_2, 0x12, v1_17, 0x13, v1_19, 0x10, v1_19_3, 0x0F, v1_19_4, 0x11, v1_20_2, 0x12, v1_21_5, 0x11, v26_4, 0x12),
    S2C_CONTAINER_SET_SLOT(PLAY, CLIENTBOUND, v1_7_2, 0x2F, v1_9, 0x16, v1_13, 0x17, v1_14, 0x16, v1_15, 0x17, v1_16, 0x16, v1_16_2, 0x15, v1_17, 0x16, v1_19, 0x13, v1_19_3, 0x12, v1_19_4, 0x14, v1_20_2, 0x15, v1_21_5, 0x14, v26_4, 0x15),
    S2C_CONTAINER_SET_CONTENT(PLAY, CLIENTBOUND, v1_7_2, 0x30, v1_9, 0x14, v1_13, 0x15, v1_14, 0x14, v1_15, 0x15, v1_16, 0x14, v1_16_2, 0x13, v1_17, 0x14, v1_19, 0x11, v1_19_3, 0x10, v1_19_4, 0x12, v1_20_2, 0x13, v1_21_5, 0x12, v26_4, 0x13),
    S2C_CONTAINER_SET_DATA(PLAY, CLIENTBOUND, v1_7_2, 0x31, v1_9, 0x15, v1_13, 0x16, v1_14, 0x15, v1_15, 0x16, v1_16, 0x15, v1_16_2, 0x14, v1_17, 0x15, v1_19, 0x12, v1_19_3, 0x11, v1_19_4, 0x13, v1_20_2, 0x14, v1_21_5, 0x13, v26_4, 0x14),
    S2C_WINDOW_CONFIRMATION(PLAY, CLIENTBOUND, v1_7_2, 0x32, v1_9, 0x11, v1_13, 0x12, v1_15, 0x13, v1_16, 0x12, v1_16_2, 0x11, v1_17, -1),
    S2C_UPDATE_SIGN(PLAY, CLIENTBOUND, v1_7_2, 0x33, v1_9, 0x46, v1_9_3, -1),
    S2C_MAP_ITEM_DATA(PLAY, CLIENTBOUND, v1_7_2, 0x34, v1_9, 0x24, v1_13, 0x26, v1_15, 0x27, v1_16, 0x26, v1_16_2, 0x25, v1_17, 0x27, v1_19, 0x24, v1_19_1, 0x26, v1_19_3, 0x25, v1_19_4, 0x29, v1_20_2, 0x2A, v1_20_5, 0x2C, v1_21_2, 0x2D, v1_21_5, 0x2C, v1_21_9, 0x31, v26_1, 0x33, v26_3, 0x34, v26_4, 0x35),
    S2C_BLOCK_ENTITY_DATA(PLAY, CLIENTBOUND, v1_7_2, 0x35, v1_9, 0x09, v1_15, 0x0A, v1_16, 0x09, v1_17, 0x0A, v1_19, 0x07, v1_19_4, 0x08, v1_20_2, 0x07, v1_21_5, 0x06, v26_4, 0x07),
    S2C_OPEN_SIGN_EDITOR(PLAY, CLIENTBOUND, v1_7_2, 0x36, v1_9, 0x2A, v1_13, 0x2C, v1_14, 0x2F, v1_15, 0x30, v1_16, 0x2F, v1_16_2, 0x2E, v1_17, 0x2F, v1_19, 0x2C, v1_19_1, 0x2E, v1_19_3, 0x2D, v1_19_4, 0x31, v1_20_2, 0x32, v1_20_5, 0x34, v1_21_2, 0x36, v1_21_5, 0x35, v1_21_9, 0x3A, v26_1, 0x3C, v26_3, 0x3D, v26_4, 0x3E),
    S2C_AWARD_STATS(PLAY, CLIENTBOUND, v1_7_2, 0x37, v1_9, 0x07, v1_16, 0x06, v1_17, 0x07, v1_19, 0x04, v1_19_4, 0x05, v1_20_2, 0x04, v1_21_5, 0x03, v26_4, 0x04),
    S2C_PLAYER_INFO(PLAY, CLIENTBOUND, v1_7_2, 0x38, v1_9, 0x2D, v1_12_1, 0x2E, v1_13, 0x30, v1_14, 0x33, v1_15, 0x34, v1_16, 0x33, v1_16_2, 0x32, v1_17, 0x36, v1_19, 0x34, v1_19_1, 0x37, v1_19_3, -1),
    S2C_PLAYER_ABILITIES(PLAY, CLIENTBOUND, v1_7_2, 0x39, v1_9, 0x2B, v1_12_1, 0x2C, v1_13, 0x2E, v1_14, 0x31, v1_15, 0x32, v1_16, 0x31, v1_16_2, 0x30, v1_17, 0x32, v1_19, 0x2F, v1_19_1, 0x31, v1_19_3, 0x30, v1_19_4, 0x34, v1_20_2, 0x36, v1_20_5, 0x38, v1_21_2, 0x3A, v1_21_5, 0x39, v1_21_9, 0x3E, v26_1, 0x40, v26_3, 0x41, v26_4, 0x42),
    S2C_COMMAND_SUGGESTIONS(PLAY, CLIENTBOUND, v1_7_2, 0x3A, v1_9, 0x0E, v1_13, 0x10, v1_15, 0x11, v1_16, 0x10, v1_16_2, 0x0F, v1_17, 0x11, v1_19, 0x0E, v1_19_3, 0x0D, v1_19_4, 0x0F, v1_20_2, 0x10, v1_21_5, 0x0F, v26_4, 0x10),
    S2C_SET_OBJECTIVE(PLAY, CLIENTBOUND, v1_7_2, 0x3B, v1_9, 0x3F, v1_12, 0x41, v1_12_1, 0x42, v1_13, 0x45, v1_14, 0x49, v1_15, 0x4A, v1_17, 0x53, v1_19_1, 0x56, v1_19_3, 0x54, v1_19_4, 0x58, v1_20_2, 0x5A, v1_20_3, 0x5C, v1_20_5, 0x5E, v1_21_2, 0x64, v1_21_5, 0x63, v1_21_9, 0x68, v26_1, 0x6A, v26_3, 0x6C, v26_4, 0x6D),
    S2C_SET_SCORE(PLAY, CLIENTBOUND, v1_7_2, 0x3C, v1_9, 0x42, v1_12, 0x44, v1_12_1, 0x45, v1_13, 0x48, v1_14, 0x4C, v1_15, 0x4D, v1_17, 0x56, v1_19_1, 0x59, v1_19_3, 0x57, v1_19_4, 0x5B, v1_20_2, 0x5D, v1_20_3, 0x5F, v1_20_5, 0x61, v1_21_2, 0x68, v1_21_5, 0x67, v1_21_9, 0x6C, v26_1, 0x6E, v26_3, 0x70, v26_4, 0x71),
    S2C_SET_DISPLAY_OBJECTIVE(PLAY, CLIENTBOUND, v1_7_2, 0x3D, v1_9, 0x38, v1_12, 0x3A, v1_12_1, 0x3B, v1_13, 0x3E, v1_14, 0x42, v1_15, 0x43, v1_17, 0x4C, v1_19_1, 0x4F, v1_19_3, 0x4D, v1_19_4, 0x51, v1_20_2, 0x53, v1_20_3, 0x55, v1_20_5, 0x57, v1_21_2, 0x5C, v1_21_5, 0x5B, v1_21_9, 0x60, v26_1, 0x62, v26_3, 0x64, v26_4, 0x65),
    S2C_SET_PLAYER_TEAM(PLAY, CLIENTBOUND, v1_7_2, 0x3E, v1_9, 0x41, v1_12, 0x43, v1_12_1, 0x44, v1_13, 0x47, v1_14, 0x4B, v1_15, 0x4C, v1_17, 0x55, v1_19_1, 0x58, v1_19_3, 0x56, v1_19_4, 0x5A, v1_20_2, 0x5C, v1_20_3, 0x5E, v1_20_5, 0x60, v1_21_2, 0x67, v1_21_5, 0x66, v1_21_9, 0x6B, v26_1, 0x6D, v26_3, 0x6F, v26_4, 0x70),
    S2C_CUSTOM_PAYLOAD(PLAY, CLIENTBOUND, v1_7_2, 0x3F, v1_9, 0x18, v1_13, 0x19, v1_14, 0x18, v1_15, 0x19, v1_16, 0x18, v1_16_2, 0x17, v1_17, 0x18, v1_19, 0x15, v1_19_1, 0x16, v1_19_3, 0x15, v1_19_4, 0x17, v1_20_2, 0x18, v1_20_5, 0x19, v1_21_5, 0x18, v26_4, 0x19),
    S2C_DISCONNECT(PLAY, CLIENTBOUND, v1_7_2, 0x40, v1_9, 0x1A, v1_13, 0x1B, v1_14, 0x1A, v1_15, 0x1B, v1_16, 0x1A, v1_16_2, 0x19, v1_17, 0x1A, v1_19, 0x17, v1_19_1, 0x19, v1_19_3, 0x17, v1_19_4, 0x1A, v1_20_2, 0x1B, v1_20_5, 0x1D, v1_21_5, 0x1C, v1_21_9, 0x20, v26_4, 0x21),
    S2C_BOSS_EVENT(PLAY, CLIENTBOUND, v1_9, 0x0C, v1_15, 0x0D, v1_16, 0x0C, v1_17, 0x0D, v1_19, 0x0A, v1_19_4, 0x0B, v1_20_2, 0x0A, v1_21_5, 0x09, v26_4, 0x0A),
    S2C_CHANGE_DIFFICULTY(PLAY, CLIENTBOUND, v1_8, 0x41, v1_9, 0x0D, v1_15, 0x0E, v1_16, 0x0D, v1_17, 0x0E, v1_19, 0x0B, v1_19_4, 0x0C, v1_20_2, 0x0B, v1_21_5, 0x0A, v26_4, 0x0B),
    S2C_COOLDOWN(PLAY, CLIENTBOUND, v1_9, 0x17, v1_13, 0x18, v1_14, 0x17, v1_15, 0x18, v1_16, 0x17, v1_16_2, 0x16, v1_17, 0x17, v1_19, 0x14, v1_19_3, 0x13, v1_19_4, 0x15, v1_20_2, 0x16, v1_20_5, 0x17, v1_21_5, 0x16, v26_4, 0x17),
    S2C_FORGET_LEVEL_CHUNK(PLAY, CLIENTBOUND, v1_9, 0x1D, v1_13, 0x1F, v1_14, 0x1D, v1_15, 0x1E, v1_16, 0x1D, v1_16_2, 0x1C, v1_17, 0x1D, v1_19, 0x1A, v1_19_1, 0x1C, v1_19_3, 0x1B, v1_19_4, 0x1E, v1_20_2, 0x1F, v1_20_5, 0x21, v1_21_2, 0x22, v1_21_5, 0x21, v1_21_9, 0x25, v26_3, 0x26, v26_4, 0x27),
    S2C_MOVE_VEHICLE(PLAY, CLIENTBOUND, v1_9, 0x29, v1_13, 0x2B, v1_14, 0x2C, v1_15, 0x2D, v1_16, 0x2C, v1_16_2, 0x2B, v1_17, 0x2C, v1_19, 0x29, v1_19_1, 0x2B, v1_19_3, 0x2A, v1_19_4, 0x2E, v1_20_2, 0x2F, v1_20_5, 0x31, v1_21_2, 0x33, v1_21_5, 0x32, v1_21_9, 0x37, v26_1, 0x39, v26_3, 0x3A, v26_4, 0x3B),
    S2C_COMBAT_EVENT(PLAY, CLIENTBOUND, v1_8, 0x42, v1_9, 0x2C, v1_12_1, 0x2D, v1_13, 0x2F, v1_14, 0x32, v1_15, 0x33, v1_16, 0x32, v1_16_2, 0x31, v1_17, -1),
    S2C_RECIPE(PLAY, CLIENTBOUND, v1_12, 0x30, v1_12_1, 0x31, v1_13, 0x34, v1_14, 0x36, v1_15, 0x37, v1_16, 0x36, v1_16_2, 0x35, v1_17, 0x39, v1_19, 0x37, v1_19_1, 0x3A, v1_19_3, 0x39, v1_19_4, 0x3D, v1_20_2, 0x3F, v1_20_5, 0x41, v1_21_2, -1),
    S2C_RESOURCE_PACK(PLAY, CLIENTBOUND, v1_8, 0x48, v1_9, 0x32, v1_12, 0x33, v1_12_1, 0x34, v1_13, 0x37, v1_14, 0x39, v1_15, 0x3A, v1_16, 0x39, v1_16_2, 0x38, v1_17, 0x3C, v1_19, 0x3A, v1_19_1, 0x3D, v1_19_3, 0x3C, v1_19_4, 0x40, v1_20_2, 0x42, v1_20_3, -1),
    S2C_SELECT_ADVANCEMENTS_TAB(PLAY, CLIENTBOUND, v1_12, 0x36, v1_12_1, 0x37, v1_13, 0x3A, v1_14, 0x3C, v1_15, 0x3D, v1_16, 0x3C, v1_17, 0x40, v1_19, 0x3E, v1_19_1, 0x41, v1_19_3, 0x40, v1_19_4, 0x44, v1_20_2, 0x46, v1_20_3, 0x48, v1_20_5, 0x4A, v1_21_2, 0x4F, v1_21_5, 0x4E, v1_21_9, 0x53, v26_1, 0x55, v26_3, 0x57, v26_4, 0x58),
    S2C_WORLD_BORDER(PLAY, CLIENTBOUND, v1_8, 0x44, v1_9, 0x35, v1_12, 0x37, v1_12_1, 0x38, v1_13, 0x3B, v1_14, 0x3D, v1_15, 0x3E, v1_16, 0x3D, v1_17, -1),
    S2C_SET_CAMERA(PLAY, CLIENTBOUND, v1_8, 0x43, v1_9, 0x36, v1_12, 0x38, v1_12_1, 0x39, v1_13, 0x3C, v1_14, 0x3E, v1_15, 0x3F, v1_16, 0x3E, v1_17, 0x47, v1_19, 0x46, v1_19_1, 0x49, v1_19_3, 0x48, v1_19_4, 0x4C, v1_20_2, 0x4E, v1_20_3, 0x50, v1_20_5, 0x52, v1_21_2, 0x57, v1_21_5, 0x56, v1_21_9, 0x5B, v26_1, 0x5D, v26_3, 0x5F, v26_4, 0x60),
    S2C_SET_PASSENGERS(PLAY, CLIENTBOUND, v1_9, 0x40, v1_12, 0x42, v1_12_1, 0x43, v1_13, 0x46, v1_14, 0x4A, v1_15, 0x4B, v1_17, 0x54, v1_19_1, 0x57, v1_19_3, 0x55, v1_19_4, 0x59, v1_20_2, 0x5B, v1_20_3, 0x5D, v1_20_5, 0x5F, v1_21_2, 0x65, v1_21_5, 0x64, v1_21_9, 0x69, v26_1, 0x6B, v26_3, 0x6D, v26_4, 0x6E),
    S2C_TITLE(PLAY, CLIENTBOUND, v1_8, 0x45, v1_12, 0x47, v1_12_1, 0x48, v1_13, 0x4B, v1_14, 0x4F, v1_15, 0x50, v1_16, 0x4F, v1_17, -1),
    S2C_SOUND(PLAY, CLIENTBOUND, v1_9, 0x47, v1_9_3, 0x46, v1_12, 0x48, v1_12_1, 0x49, v1_13, 0x4D, v1_14, 0x51, v1_15, 0x52, v1_16, 0x51, v1_17, 0x5C, v1_18, 0x5D, v1_19_1, 0x60, v1_19_3, 0x5E, v1_19_4, 0x62, v1_20_2, 0x64, v1_20_3, 0x66, v1_20_5, 0x68, v1_21_2, 0x6F, v1_21_5, 0x6E, v1_21_9, 0x73, v26_1, 0x75, v26_3, 0x77, v26_4, 0x78),
    S2C_TAB_LIST(PLAY, CLIENTBOUND, v1_8, 0x47, v1_9, 0x48, v1_9_3, 0x47, v1_12, 0x49, v1_12_1, 0x4A, v1_13, 0x4E, v1_14, 0x53, v1_15, 0x54, v1_16, 0x53, v1_17, 0x5E, v1_18, 0x5F, v1_19, 0x60, v1_19_1, 0x63, v1_19_3, 0x61, v1_19_4, 0x65, v1_20_2, 0x68, v1_20_3, 0x6A, v1_20_5, 0x6D, v1_21_2, 0x74, v1_21_5, 0x73, v1_21_9, 0x78, v26_1, 0x7A, v26_3, 0x7D, v26_4, 0x7E),
    S2C_UPDATE_ADVANCEMENTS(PLAY, CLIENTBOUND, v1_12, 0x4C, v1_12_1, 0x4D, v1_13, 0x51, v1_14, 0x57, v1_15, 0x58, v1_16, 0x57, v1_17, 0x62, v1_18, 0x63, v1_19, 0x64, v1_19_1, 0x67, v1_19_3, 0x65, v1_19_4, 0x69, v1_20_2, 0x6C, v1_20_3, 0x70, v1_20_5, 0x74, v1_21_2, 0x7B, v1_21_9, 0x80, v26_1, 0x82, v26_3, 0x85, v26_4, 0x86),
    S2C_PLACE_GHOST_RECIPE(PLAY, CLIENTBOUND, v1_12_1, 0x2B, v1_13, 0x2D, v1_14, 0x30, v1_15, 0x31, v1_16, 0x30, v1_16_2, 0x2F, v1_17, 0x31, v1_19, 0x2E, v1_19_1, 0x30, v1_19_3, 0x2F, v1_19_4, 0x33, v1_20_2, 0x35, v1_20_5, 0x37, v1_21_2, 0x39, v1_21_5, 0x38, v1_21_9, 0x3D, v26_1, 0x3F, v26_3, 0x40, v26_4, 0x41),
    S2C_COMMANDS(PLAY, CLIENTBOUND, v1_13, 0x11, v1_15, 0x12, v1_16, 0x11, v1_16_2, 0x10, v1_17, 0x12, v1_19, 0x0F, v1_19_3, 0x0E, v1_19_4, 0x10, v1_20_2, 0x11, v1_21_5, 0x10, v26_4, 0x11),
    S2C_TAG_QUERY(PLAY, CLIENTBOUND, v1_13, 0x1D, v1_14, 0x54, v1_15, 0x55, v1_16, 0x54, v1_17, 0x5F, v1_18, 0x60, v1_19, 0x61, v1_19_1, 0x64, v1_19_3, 0x62, v1_19_4, 0x66, v1_20_2, 0x69, v1_20_3, 0x6B, v1_20_5, 0x6E, v1_21_2, 0x75, v1_21_5, 0x74, v1_21_9, 0x79, v26_1, 0x7B, v26_3, 0x7E, v26_4, 0x7F),
    S2C_PLAYER_LOOK_AT(PLAY, CLIENTBOUND, v1_13, 0x31, v1_14, 0x34, v1_15, 0x35, v1_16, 0x34, v1_16_2, 0x33, v1_17, 0x37, v1_19, 0x35, v1_19_1, 0x38, v1_19_3, 0x37, v1_19_4, 0x3B, v1_20_2, 0x3D, v1_20_5, 0x3F, v1_21_2, 0x41, v1_21_5, 0x40, v1_21_9, 0x45, v26_1, 0x47, v26_3, 0x48, v26_4, 0x49),
    S2C_STOP_SOUND(PLAY, CLIENTBOUND, v1_13, 0x4C, v1_14, 0x52, v1_15, 0x53, v1_16, 0x52, v1_17, 0x5D, v1_18, 0x5E, v1_19_1, 0x61, v1_19_3, 0x5F, v1_19_4, 0x63, v1_20_2, 0x66, v1_20_3, 0x68, v1_20_5, 0x6A, v1_21_2, 0x71, v1_21_5, 0x70, v1_21_9, 0x75, v26_1, 0x77, v26_3, 0x79, v26_4, 0x7A),
    S2C_UPDATE_RECIPES(PLAY, CLIENTBOUND, v1_13, 0x54, v1_14, 0x5A, v1_15, 0x5B, v1_16, 0x5A, v1_17, 0x65, v1_18, 0x66, v1_19, 0x67, v1_19_1, 0x6A, v1_19_3, 0x69, v1_19_4, 0x6D, v1_20_2, 0x6F, v1_20_3, 0x73, v1_20_5, 0x77, v1_21_2, 0x7E, v1_21_9, 0x83, v26_1, 0x85, v26_3, 0x88, v26_4, 0x89),
    S2C_UPDATE_TAGS(PLAY, CLIENTBOUND, v1_13, 0x55, v1_14, 0x5B, v1_15, 0x5C, v1_16, 0x5B, v1_17, 0x66, v1_18, 0x67, v1_19, 0x68, v1_19_1, 0x6B, v1_19_3, 0x6A, v1_19_4, 0x6E, v1_20_2, 0x70, v1_20_3, 0x74, v1_20_5, 0x78, v1_21_2, 0x7F, v1_21_9, 0x84, v26_1, 0x86, v26_3, 0x89, v26_4, 0x8A),
    S2C_MOUNT_SCREEN_OPEN(PLAY, CLIENTBOUND, v1_14, 0x1F, v1_15, 0x20, v1_16, 0x1F, v1_16_2, 0x1E, v1_17, 0x1F, v1_19, 0x1C, v1_19_1, 0x1E, v1_19_3, 0x1D, v1_19_4, 0x20, v1_20_2, 0x21, v1_20_5, 0x23, v1_21_2, 0x24, v1_21_5, 0x23, v1_21_9, 0x28, v26_1, 0x29, v26_3, 0x2A, v26_4, 0x2B),
    S2C_LIGHT_UPDATE(PLAY, CLIENTBOUND, v1_14, 0x24, v1_15, 0x25, v1_16, 0x24, v1_16_2, 0x23, v1_17, 0x25, v1_19, 0x22, v1_19_1, 0x24, v1_19_3, 0x23, v1_19_4, 0x27, v1_20_2, 0x28, v1_20_5, 0x2A, v1_21_2, 0x2B, v1_21_5, 0x2A, v1_21_9, 0x2F, v26_1, 0x30, v26_3, 0x31, v26_4, 0x32),
    S2C_MERCHANT_OFFERS(PLAY, CLIENTBOUND, v1_14, 0x27, v1_15, 0x28, v1_16, 0x27, v1_16_2, 0x26, v1_17, 0x28, v1_19, 0x25, v1_19_1, 0x27, v1_19_3, 0x26, v1_19_4, 0x2A, v1_20_2, 0x2B, v1_20_5, 0x2D, v1_21_2, 0x2E, v1_21_5, 0x2D, v1_21_9, 0x32, v26_1, 0x34, v26_3, 0x35, v26_4, 0x36),
    S2C_OPEN_BOOK(PLAY, CLIENTBOUND, v1_14, 0x2D, v1_15, 0x2E, v1_16, 0x2D, v1_16_2, 0x2C, v1_17, 0x2D, v1_19, 0x2A, v1_19_1, 0x2C, v1_19_3, 0x2B, v1_19_4, 0x2F, v1_20_2, 0x30, v1_20_5, 0x32, v1_21_2, 0x34, v1_21_5, 0x33, v1_21_9, 0x38, v26_1, 0x3A, v26_3, 0x3B, v26_4, 0x3C),
    S2C_SET_CHUNK_CACHE_CENTER(PLAY, CLIENTBOUND, v1_14, 0x40, v1_15, 0x41, v1_16, 0x40, v1_17, 0x49, v1_19, 0x48, v1_19_1, 0x4B, v1_19_3, 0x4A, v1_19_4, 0x4E, v1_20_2, 0x50, v1_20_3, 0x52, v1_20_5, 0x54, v1_21_2, 0x58, v1_21_5, 0x57, v1_21_9, 0x5C, v26_1, 0x5E, v26_3, 0x60, v26_4, 0x61),
    S2C_SET_CHUNK_CACHE_RADIUS(PLAY, CLIENTBOUND, v1_14, 0x41, v1_15, 0x42, v1_16, 0x41, v1_17, 0x4A, v1_19, 0x49, v1_19_1, 0x4C, v1_19_3, 0x4B, v1_19_4, 0x4F, v1_20_2, 0x51, v1_20_3, 0x53, v1_20_5, 0x55, v1_21_2, 0x59, v1_21_5, 0x58, v1_21_9, 0x5D, v26_1, 0x5F, v26_3, 0x61, v26_4, 0x62),
    S2C_SOUND_ENTITY(PLAY, CLIENTBOUND, v1_14, 0x50, v1_15, 0x51, v1_16, 0x50, v1_17, 0x5B, v1_18, 0x5C, v1_19_1, 0x5F, v1_19_3, 0x5D, v1_19_4, 0x61, v1_20_2, 0x63, v1_20_3, 0x65, v1_20_5, 0x67, v1_21_2, 0x6E, v1_21_5, 0x6D, v1_21_9, 0x72, v26_1, 0x74, v26_3, 0x76, v26_4, 0x77),
    S2C_ACKNOWLEDGE_PLAYER_DIGGING(PLAY, CLIENTBOUND, v1_14_4, 0x5C, v1_15, 0x08, v1_16, 0x07, v1_17, 0x08, v1_19, -1),
    S2C_ADD_VIBRATION_SIGNAL(PLAY, CLIENTBOUND, v1_17, 0x05, v1_19, -1),
    S2C_CLEAR_TITLES(PLAY, CLIENTBOUND, v1_17, 0x10, v1_19, 0x0D, v1_19_3, 0x0C, v1_19_4, 0x0E, v1_20_2, 0x0F, v1_21_5, 0x0E, v26_4, 0x0F),
    S2C_INITIALIZE_BORDER(PLAY, CLIENTBOUND, v1_17, 0x20, v1_19, 0x1D, v1_19_1, 0x1F, v1_19_3, 0x1E, v1_19_4, 0x22, v1_20_2, 0x23, v1_20_5, 0x25, v1_21_2, 0x26, v1_21_5, 0x25, v1_21_9, 0x2A, v26_1, 0x2B, v26_3, 0x2C, v26_4, 0x2D),
    S2C_PING(PLAY, CLIENTBOUND, v1_17, 0x30, v1_19, 0x2D, v1_19_1, 0x2F, v1_19_3, 0x2E, v1_19_4, 0x32, v1_20_2, 0x33, v1_20_5, 0x35, v1_21_2, 0x37, v1_21_5, 0x36, v1_21_9, 0x3B, v26_1, 0x3D, v26_3, 0x3E, v26_4, 0x3F),
    S2C_PLAYER_COMBAT_END(PLAY, CLIENTBOUND, v1_17, 0x33, v1_19, 0x31, v1_19_1, 0x34, v1_19_3, 0x32, v1_19_4, 0x36, v1_20_2, 0x38, v1_20_5, 0x3A, v1_21_2, 0x3C, v1_21_5, 0x3B, v1_21_9, 0x40, v26_1, 0x42, v26_3, 0x43, v26_4, 0x44),
    S2C_PLAYER_COMBAT_ENTER(PLAY, CLIENTBOUND, v1_17, 0x34, v1_19, 0x32, v1_19_1, 0x35, v1_19_3, 0x33, v1_19_4, 0x37, v1_20_2, 0x39, v1_20_5, 0x3B, v1_21_2, 0x3D, v1_21_5, 0x3C, v1_21_9, 0x41, v26_1, 0x43, v26_3, 0x44, v26_4, 0x45),
    S2C_PLAYER_COMBAT_KILL(PLAY, CLIENTBOUND, v1_17, 0x35, v1_19, 0x33, v1_19_1, 0x36, v1_19_3, 0x34, v1_19_4, 0x38, v1_20_2, 0x3A, v1_20_5, 0x3C, v1_21_2, 0x3E, v1_21_5, 0x3D, v1_21_9, 0x42, v26_1, 0x44, v26_3, 0x45, v26_4, 0x46),
    S2C_SET_ACTION_BAR_TEXT(PLAY, CLIENTBOUND, v1_17, 0x41, v1_19, 0x40, v1_19_1, 0x43, v1_19_3, 0x42, v1_19_4, 0x46, v1_20_2, 0x48, v1_20_3, 0x4A, v1_20_5, 0x4C, v1_21_2, 0x51, v1_21_5, 0x50, v1_21_9, 0x55, v26_1, 0x57, v26_3, 0x59, v26_4, 0x5A),
    S2C_SET_BORDER_CENTER(PLAY, CLIENTBOUND, v1_17, 0x42, v1_19, 0x41, v1_19_1, 0x44, v1_19_3, 0x43, v1_19_4, 0x47, v1_20_2, 0x49, v1_20_3, 0x4B, v1_20_5, 0x4D, v1_21_2, 0x52, v1_21_5, 0x51, v1_21_9, 0x56, v26_1, 0x58, v26_3, 0x5A, v26_4, 0x5B),
    S2C_SET_BORDER_LERP_SIZE(PLAY, CLIENTBOUND, v1_17, 0x43, v1_19, 0x42, v1_19_1, 0x45, v1_19_3, 0x44, v1_19_4, 0x48, v1_20_2, 0x4A, v1_20_3, 0x4C, v1_20_5, 0x4E, v1_21_2, 0x53, v1_21_5, 0x52, v1_21_9, 0x57, v26_1, 0x59, v26_3, 0x5B, v26_4, 0x5C),
    S2C_SET_BORDER_SIZE(PLAY, CLIENTBOUND, v1_17, 0x44, v1_19, 0x43, v1_19_1, 0x46, v1_19_3, 0x45, v1_19_4, 0x49, v1_20_2, 0x4B, v1_20_3, 0x4D, v1_20_5, 0x4F, v1_21_2, 0x54, v1_21_5, 0x53, v1_21_9, 0x58, v26_1, 0x5A, v26_3, 0x5C, v26_4, 0x5D),
    S2C_SET_BORDER_WARNING_DELAY(PLAY, CLIENTBOUND, v1_17, 0x45, v1_19, 0x44, v1_19_1, 0x47, v1_19_3, 0x46, v1_19_4, 0x4A, v1_20_2, 0x4C, v1_20_3, 0x4E, v1_20_5, 0x50, v1_21_2, 0x55, v1_21_5, 0x54, v1_21_9, 0x59, v26_1, 0x5B, v26_3, 0x5D, v26_4, 0x5E),
    S2C_SET_BORDER_WARNING_DISTANCE(PLAY, CLIENTBOUND, v1_17, 0x46, v1_19, 0x45, v1_19_1, 0x48, v1_19_3, 0x47, v1_19_4, 0x4B, v1_20_2, 0x4D, v1_20_3, 0x4F, v1_20_5, 0x51, v1_21_2, 0x56, v1_21_5, 0x55, v1_21_9, 0x5A, v26_1, 0x5C, v26_3, 0x5E, v26_4, 0x5F),
    S2C_SET_SUBTITLE_TEXT(PLAY, CLIENTBOUND, v1_17, 0x57, v1_18, 0x58, v1_19_1, 0x5B, v1_19_3, 0x59, v1_19_4, 0x5D, v1_20_2, 0x5F, v1_20_3, 0x61, v1_20_5, 0x63, v1_21_2, 0x6A, v1_21_5, 0x69, v1_21_9, 0x6E, v26_1, 0x70, v26_3, 0x72, v26_4, 0x73),
    S2C_SET_TITLE_TEXT(PLAY, CLIENTBOUND, v1_17, 0x59, v1_18, 0x5A, v1_19_1, 0x5D, v1_19_3, 0x5B, v1_19_4, 0x5F, v1_20_2, 0x61, v1_20_3, 0x63, v1_20_5, 0x65, v1_21_2, 0x6C, v1_21_5, 0x6B, v1_21_9, 0x70, v26_1, 0x72, v26_3, 0x74, v26_4, 0x75),
    S2C_SET_TITLES_ANIMATION(PLAY, CLIENTBOUND, v1_17, 0x5A, v1_18, 0x5B, v1_19_1, 0x5E, v1_19_3, 0x5C, v1_19_4, 0x60, v1_20_2, 0x62, v1_20_3, 0x64, v1_20_5, 0x66, v1_21_2, 0x6D, v1_21_5, 0x6C, v1_21_9, 0x71, v26_1, 0x73, v26_3, 0x75, v26_4, 0x76),
    S2C_SET_SIMULATION_DISTANCE(PLAY, CLIENTBOUND, v1_18, 0x57, v1_19_1, 0x5A, v1_19_3, 0x58, v1_19_4, 0x5C, v1_20_2, 0x5E, v1_20_3, 0x60, v1_20_5, 0x62, v1_21_2, 0x69, v1_21_5, 0x68, v1_21_9, 0x6D, v26_1, 0x6F, v26_3, 0x71, v26_4, 0x72),
    S2C_BLOCK_CHANGED_ACK(PLAY, CLIENTBOUND, v1_19, 0x05, v1_19_4, 0x06, v1_20_2, 0x05, v1_21_5, 0x04, v26_4, 0x05),
    S2C_CHAT_PREVIEW(PLAY, CLIENTBOUND, v1_19, 0x0C, v1_19_3, -1),
    S2C_PLAYER_CHAT(PLAY, CLIENTBOUND, v1_19, 0x30, v1_19_1, 0x33, v1_19_3, 0x31, v1_19_4, 0x35, v1_20_2, 0x37, v1_20_5, 0x39, v1_21_2, 0x3B, v1_21_5, 0x3A, v1_21_9, 0x3F, v26_1, 0x41, v26_3, 0x42, v26_4, 0x43),
    S2C_SERVER_DATA(PLAY, CLIENTBOUND, v1_19, 0x3F, v1_19_1, 0x42, v1_19_3, 0x41, v1_19_4, 0x45, v1_20_2, 0x47, v1_20_3, 0x49, v1_20_5, 0x4B, v1_21_2, 0x50, v1_21_5, 0x4F, v1_21_9, 0x54, v26_1, 0x56, v26_3, 0x58, v26_4, 0x59),
    S2C_SET_DISPLAY_CHAT_PREVIEW(PLAY, CLIENTBOUND, v1_19, 0x4B, v1_19_1, 0x4E, v1_19_3, -1),
    S2C_SYSTEM_CHAT(PLAY, CLIENTBOUND, v1_19, 0x5F, v1_19_1, 0x62, v1_19_3, 0x60, v1_19_4, 0x64, v1_20_2, 0x67, v1_20_3, 0x69, v1_20_5, 0x6C, v1_21_2, 0x73, v1_21_5, 0x72, v1_21_9, 0x77, v26_1, 0x79, v26_3, 0x7C, v26_4, 0x7D),
    S2C_CUSTOM_CHAT_COMPLETIONS(PLAY, CLIENTBOUND, v1_19_1, 0x15, v1_19_3, 0x14, v1_19_4, 0x16, v1_20_2, 0x17, v1_20_5, 0x18, v1_21_5, 0x17, v26_4, 0x18),
    S2C_DELETE_CHAT(PLAY, CLIENTBOUND, v1_19_1, 0x18, v1_19_3, 0x16, v1_19_4, 0x19, v1_20_2, 0x1A, v1_20_5, 0x1C, v1_21_5, 0x1B, v1_21_9, 0x1F, v26_4, 0x20),
    S2C_PLAYER_CHAT_HEADER(PLAY, CLIENTBOUND, v1_19_1, 0x32, v1_19_3, -1),
    S2C_DISGUISED_CHAT(PLAY, CLIENTBOUND, v1_19_3, 0x18, v1_19_4, 0x1B, v1_20_2, 0x1C, v1_20_5, 0x1E, v1_21_5, 0x1D, v1_21_9, 0x21, v26_4, 0x22),
    S2C_PLAYER_INFO_REMOVE(PLAY, CLIENTBOUND, v1_19_3, 0x35, v1_19_4, 0x39, v1_20_2, 0x3B, v1_20_5, 0x3D, v1_21_2, 0x3F, v1_21_5, 0x3E, v1_21_9, 0x43, v26_1, 0x45, v26_3, 0x46, v26_4, 0x47),
    S2C_PLAYER_INFO_UPDATE(PLAY, CLIENTBOUND, v1_19_3, 0x36, v1_19_4, 0x3A, v1_20_2, 0x3C, v1_20_5, 0x3E, v1_21_2, 0x40, v1_21_5, 0x3F, v1_21_9, 0x44, v26_1, 0x46, v26_3, 0x47, v26_4, 0x48),
    S2C_UPDATE_ENABLED_FEATURES(PLAY, CLIENTBOUND, v1_19_3, 0x67, v1_19_4, 0x6B, v1_20_2, -1),
    S2C_BUNDLE(PLAY, CLIENTBOUND, v1_19_4, 0x00),
    S2C_CHUNKS_BIOMES(PLAY, CLIENTBOUND, v1_19_4, 0x0D, v1_20_2, 0x0E, v1_21_5, 0x0D, v26_4, 0x0E),
    S2C_DAMAGE_EVENT(PLAY, CLIENTBOUND, v1_19_4, 0x18, v1_20_2, 0x19, v1_20_5, 0x1A, v1_21_5, 0x19, v26_4, 0x1A),
    S2C_HURT_ANIMATION(PLAY, CLIENTBOUND, v1_19_4, 0x21, v1_20_2, 0x22, v1_20_5, 0x24, v1_21_2, 0x25, v1_21_5, 0x24, v1_21_9, 0x29, v26_1, 0x2A, v26_3, 0x2B, v26_4, 0x2C),
    S2C_CHUNK_BATCH_FINISHED(PLAY, CLIENTBOUND, v1_20_2, 0x0C, v1_21_5, 0x0B, v26_4, 0x0C),
    S2C_CHUNK_BATCH_START(PLAY, CLIENTBOUND, v1_20_2, 0x0D, v1_21_5, 0x0C, v26_4, 0x0D),
    S2C_PONG_RESPONSE(PLAY, CLIENTBOUND, v1_20_2, 0x34, v1_20_5, 0x36, v1_21_2, 0x38, v1_21_5, 0x37, v1_21_9, 0x3C, v26_1, 0x3E, v26_3, 0x3F, v26_4, 0x40),
    S2C_START_CONFIGURATION(PLAY, CLIENTBOUND, v1_20_2, 0x65, v1_20_3, 0x67, v1_20_5, 0x69, v1_21_2, 0x70, v1_21_5, 0x6F, v1_21_9, 0x74, v26_1, 0x76, v26_3, 0x78, v26_4, 0x79),
    S2C_RESET_SCORE(PLAY, CLIENTBOUND, v1_20_3, 0x42, v1_20_5, 0x44, v1_21_2, 0x49, v1_21_5, 0x48, v1_21_9, 0x4D, v26_1, 0x4F, v26_3, 0x50, v26_4, 0x51),
    S2C_RESOURCE_PACK_POP(PLAY, CLIENTBOUND, v1_20_3, 0x43, v1_20_5, 0x45, v1_21_2, 0x4A, v1_21_5, 0x49, v1_21_9, 0x4E, v26_1, 0x50, v26_3, 0x51, v26_4, 0x52),
    S2C_RESOURCE_PACK_PUSH(PLAY, CLIENTBOUND, v1_20_3, 0x44, v1_20_5, 0x46, v1_21_2, 0x4B, v1_21_5, 0x4A, v1_21_9, 0x4F, v26_1, 0x51, v26_3, 0x52, v26_4, 0x53),
    S2C_TICKING_STATE(PLAY, CLIENTBOUND, v1_20_3, 0x6E, v1_20_5, 0x71, v1_21_2, 0x78, v1_21_9, 0x7D, v26_1, 0x7F, v26_3, 0x82, v26_4, 0x83),
    S2C_TICKING_STEP(PLAY, CLIENTBOUND, v1_20_3, 0x6F, v1_20_5, 0x72, v1_21_2, 0x79, v1_21_9, 0x7E, v26_1, 0x80, v26_3, 0x83, v26_4, 0x84),
    S2C_COOKIE_REQUEST(PLAY, CLIENTBOUND, v1_20_5, 0x16, v1_21_5, 0x15, v26_4, 0x16),
    S2C_DEBUG_SAMPLE(PLAY, CLIENTBOUND, v1_20_5, 0x1B, v1_21_5, 0x1A, v1_21_9, 0x1E, v26_4, 0x1F),
    S2C_STORE_COOKIE(PLAY, CLIENTBOUND, v1_20_5, 0x6B, v1_21_2, 0x72, v1_21_5, 0x71, v1_21_9, 0x76, v26_1, 0x78, v26_3, 0x7A, v26_4, 0x7B),
    S2C_TRANSFER(PLAY, CLIENTBOUND, v1_20_5, 0x73, v1_21_2, 0x7A, v1_21_9, 0x7F, v26_1, 0x81, v26_3, 0x84, v26_4, 0x85),
    S2C_PROJECTILE_POWER(PLAY, CLIENTBOUND, v1_20_5, 0x79, v1_21_2, 0x80, v1_21_9, 0x85, v26_1, 0x87, v26_3, 0x8A, v26_4, 0x8B),
    S2C_SET_COMPRESSION(PLAY, CLIENTBOUND, v1_8, 0x46, v1_9, -1),
    S2C_UPDATE_ENTITY_NBT(PLAY, CLIENTBOUND, v1_8, 0x49, v1_9, -1),
    S2C_CUSTOM_REPORT_DETAILS(PLAY, CLIENTBOUND, v1_21, 0x7A, v1_21_2, 0x81, v1_21_9, 0x86, v26_1, 0x88, v26_3, 0x8B, v26_4, 0x8C),
    S2C_SERVER_LINKS(PLAY, CLIENTBOUND, v1_21, 0x7B, v1_21_2, 0x82, v1_21_9, 0x87, v26_1, 0x89, v26_3, 0x8C, v26_4, 0x8D),
    S2C_ENTITY_POSITION_SYNC(PLAY, CLIENTBOUND, v1_21_2, 0x20, v1_21_5, 0x1F, v1_21_9, 0x23, v26_4, 0x24),
    S2C_MOVE_MINECART_ALONG_TRACK(PLAY, CLIENTBOUND, v1_21_2, 0x31, v1_21_5, 0x30, v1_21_9, 0x35, v26_1, 0x37, v26_3, 0x38, v26_4, 0x39),
    S2C_PLAYER_ROTATION(PLAY, CLIENTBOUND, v1_21_2, 0x43, v1_21_5, 0x42, v1_21_9, 0x47, v26_1, 0x49, v26_3, 0x4A, v26_4, 0x4B),
    S2C_RECIPE_BOOK_ADD(PLAY, CLIENTBOUND, v1_21_2, 0x44, v1_21_5, 0x43, v1_21_9, 0x48, v26_1, 0x4A, v26_3, 0x4B, v26_4, 0x4C),
    S2C_RECIPE_BOOK_REMOVE(PLAY, CLIENTBOUND, v1_21_2, 0x45, v1_21_5, 0x44, v1_21_9, 0x49, v26_1, 0x4B, v26_3, 0x4C, v26_4, 0x4D),
    S2C_RECIPE_BOOK_SETTINGS(PLAY, CLIENTBOUND, v1_21_2, 0x46, v1_21_5, 0x45, v1_21_9, 0x4A, v26_1, 0x4C, v26_3, 0x4D, v26_4, 0x4E),
    S2C_SET_CURSOR_ITEM(PLAY, CLIENTBOUND, v1_21_2, 0x5A, v1_21_5, 0x59, v1_21_9, 0x5E, v26_1, 0x60, v26_3, 0x62, v26_4, 0x63),
    S2C_SET_PLAYER_INVENTORY(PLAY, CLIENTBOUND, v1_21_2, 0x66, v1_21_5, 0x65, v1_21_9, 0x6A, v26_1, 0x6C, v26_3, 0x6E, v26_4, 0x6F),
    S2C_TEST_INSTANCE_BLOCK_STATUS(PLAY, CLIENTBOUND, v1_21_5, 0x77, v1_21_9, 0x7C, v26_1, 0x7E, v26_3, 0x81, v26_4, 0x82),
    S2C_WAYPOINT(PLAY, CLIENTBOUND, v1_21_6, 0x83, v1_21_9, 0x88, v26_1, 0x8A, v26_3, 0x8D, v26_4, 0x8E),
    S2C_CLEAR_DIALOG(PLAY, CLIENTBOUND, v1_21_6, 0x84, v1_21_9, 0x89, v26_1, 0x8B, v26_3, 0x8E, v26_4, 0x8F),
    S2C_SHOW_DIALOG(PLAY, CLIENTBOUND, v1_21_6, 0x85, v1_21_9, 0x8A, v26_1, 0x8C, v26_3, 0x8F, v26_4, 0x90),
    S2C_DEBUG_BLOCK_VALUE(PLAY, CLIENTBOUND, v1_21_9, 0x1A, v26_4, 0x1B),
    S2C_DEBUG_CHUNK_VALUE(PLAY, CLIENTBOUND, v1_21_9, 0x1B, v26_4, 0x1C),
    S2C_DEBUG_ENTITY_VALUE(PLAY, CLIENTBOUND, v1_21_9, 0x1C, v26_4, 0x1D),
    S2C_DEBUG_EVENT(PLAY, CLIENTBOUND, v1_21_9, 0x1D, v26_4, 0x1E),
    S2C_GAME_TEST_HIGHLIGHT_POS(PLAY, CLIENTBOUND, v1_21_9, 0x27, v26_1, 0x28, v26_3, 0x29, v26_4, 0x2A),
    S2C_GAME_RULE_VALUES(PLAY, CLIENTBOUND, v26_1, 0x27, v26_3, 0x28, v26_4, 0x29),
    S2C_LOW_DISK_SPACE_WARNING(PLAY, CLIENTBOUND, v26_1, 0x32, v26_3, 0x33, v26_4, 0x34),
    S2C_ADD_TRANSIENT_BLOCK(PLAY, CLIENTBOUND, v26_3, 0x25, v26_4, 0x26),
    S2C_POST_EFFECTS(PLAY, CLIENTBOUND, v26_3, 0x53, v26_4, 0x54),
    S2C_SWING_ANIMATION(PLAY, CLIENTBOUND, v26_3, 0x7B, v26_4, 0x7C),
    S2C_ADD_ENTITY_MOTION(PLAY, CLIENTBOUND, v26_4, 0x02),


    // Configuration
    // Client -> Server
    C2S_CONFIG_CLIENT_INFORMATION(CONFIGURATION, SERVERBOUND, v1_20_2, 0x00),
    C2S_CONFIG_CUSTOM_PAYLOAD(CONFIGURATION, SERVERBOUND, v1_20_2, 0x01, v1_20_5, 0x02),
    C2S_CONFIG_FINISH_CONFIGURATION(CONFIGURATION, SERVERBOUND, v1_20_2, 0x02, v1_20_5, 0x03),
    C2S_CONFIG_KEEP_ALIVE(CONFIGURATION, SERVERBOUND, v1_20_2, 0x03, v1_20_5, 0x04),
    C2S_CONFIG_PONG(CONFIGURATION, SERVERBOUND, v1_20_2, 0x04, v1_20_5, 0x05),
    C2S_CONFIG_RESOURCE_PACK(CONFIGURATION, SERVERBOUND, v1_20_2, 0x05, v1_20_5, 0x06),
    C2S_CONFIG_COOKIE_RESPONSE(CONFIGURATION, SERVERBOUND, v1_20_5, 0x01),
    C2S_CONFIG_SELECT_KNOWN_PACKS(CONFIGURATION, SERVERBOUND, v1_20_5, 0x07),
    C2S_CONFIG_CUSTOM_CLICK_ACTION(CONFIGURATION, SERVERBOUND, v1_21_6, 0x08),
    C2S_CONFIG_ACCEPT_CODE_OF_CONDUCT(CONFIGURATION, SERVERBOUND, v1_21_9, 0x09),

    // Server -> Client
    S2C_CONFIG_CUSTOM_PAYLOAD(CONFIGURATION, CLIENTBOUND, v1_20_2, 0x00, v1_20_5, 0x01),
    S2C_CONFIG_DISCONNECT(CONFIGURATION, CLIENTBOUND, v1_20_2, 0x01, v1_20_5, 0x02),
    S2C_CONFIG_FINISH_CONFIGURATION(CONFIGURATION, CLIENTBOUND, v1_20_2, 0x02, v1_20_5, 0x03),
    S2C_CONFIG_KEEP_ALIVE(CONFIGURATION, CLIENTBOUND, v1_20_2, 0x03, v1_20_5, 0x04),
    S2C_CONFIG_PING(CONFIGURATION, CLIENTBOUND, v1_20_2, 0x04, v1_20_5, 0x05),
    S2C_CONFIG_REGISTRY_DATA(CONFIGURATION, CLIENTBOUND, v1_20_2, 0x05, v1_20_5, 0x07),
    S2C_CONFIG_RESOURCE_PACK(CONFIGURATION, CLIENTBOUND, v1_20_2, 0x06, v1_20_3, -1),
    S2C_CONFIG_UPDATE_ENABLED_FEATURES(CONFIGURATION, CLIENTBOUND, v1_20_2, 0x07, v1_20_3, 0x08, v1_20_5, 0x0C, v26_3, 0x0D),
    S2C_CONFIG_UPDATE_TAGS(CONFIGURATION, CLIENTBOUND, v1_20_2, 0x08, v1_20_3, 0x09, v1_20_5, 0x0D, v26_3, 0x0E),
    S2C_CONFIG_RESOURCE_PACK_POP(CONFIGURATION, CLIENTBOUND, v1_20_3, 0x06, v1_20_5, 0x08),
    S2C_CONFIG_RESOURCE_PACK_PUSH(CONFIGURATION, CLIENTBOUND, v1_20_3, 0x07, v1_20_5, 0x09),
    S2C_CONFIG_COOKIE_REQUEST(CONFIGURATION, CLIENTBOUND, v1_20_5, 0x00),
    S2C_CONFIG_RESET_CHAT(CONFIGURATION, CLIENTBOUND, v1_20_5, 0x06),
    S2C_CONFIG_STORE_COOKIE(CONFIGURATION, CLIENTBOUND, v1_20_5, 0x0A, v26_3, 0x0B),
    S2C_CONFIG_TRANSFER(CONFIGURATION, CLIENTBOUND, v1_20_5, 0x0B, v26_3, 0x0C),
    S2C_CONFIG_SELECT_KNOWN_PACKS(CONFIGURATION, CLIENTBOUND, v1_20_5, 0x0E, v26_3, 0x0F),
    S2C_CONFIG_CUSTOM_REPORT_DETAILS(CONFIGURATION, CLIENTBOUND, v1_21, 0x0F, v26_3, 0x10),
    S2C_CONFIG_SERVER_LINKS(CONFIGURATION, CLIENTBOUND, v1_21, 0x10, v26_3, 0x11),
    S2C_CONFIG_CLEAR_DIALOG(CONFIGURATION, CLIENTBOUND, v1_21_6, 0x11, v26_3, 0x12),
    S2C_CONFIG_SHOW_DIALOG(CONFIGURATION, CLIENTBOUND, v1_21_6, 0x12, v26_3, 0x13),
    S2C_CONFIG_CODE_OF_CONDUCT(CONFIGURATION, CLIENTBOUND, v1_21_9, 0x13, v26_3, 0x14),
    S2C_CONFIG_POST_EFFECTS(CONFIGURATION, CLIENTBOUND, v26_3, 0x0A),
    S2C_CONFIG_COMMANDS(CONFIGURATION, CLIENTBOUND, v26_4, 0x15),
    ;


    private static final int DIRECTION_COUNT = PacketDirection.values().length;
    private static final int LOOKUP_SIZE = ConnectionState.values().length * DIRECTION_COUNT;

    /**
     * The packets of a connection state and packet direction, indexed by {@link #lookupIndex}.
     */
    private static final MCPackets[][] PACKETS_BY_STATE_AND_DIRECTION;
    /**
     * The ids of all packets for a given protocol version, indexed by protocol version and packet ordinal.
     * Unknown protocol versions are null.
     */
    private static final int[][] IDS_BY_VERSION;

    static {
        final MCPackets[] packets = values();

        // Prefill with lists, then add packets
        final List<List<MCPackets>> packetsByStateAndDirection = new ArrayList<>();
        for (int i = 0; i < LOOKUP_SIZE; i++) {
            packetsByStateAndDirection.add(new ArrayList<>());
        }
        for (final MCPackets packet : packets) {
            packetsByStateAndDirection.get(lookupIndex(packet.state, packet.direction)).add(packet);
        }
        // Add to the array
        PACKETS_BY_STATE_AND_DIRECTION = new MCPackets[LOOKUP_SIZE][];
        for (int i = 0; i < LOOKUP_SIZE; i++) {
            PACKETS_BY_STATE_AND_DIRECTION[i] = packetsByStateAndDirection.get(i).toArray(new MCPackets[0]);
        }

        // Fill ids by version
        final Integer highestVersion = Collections.max(ALL_VERSIONS.keySet());
        IDS_BY_VERSION = new int[highestVersion + 1][];
        for (final int protocolVersion : ALL_VERSIONS.keySet()) {
            final int[] ids = new int[packets.length];
            for (int i = 0; i < packets.length; i++) {
                ids[i] = packets[i].calculateId(protocolVersion);
            }
            IDS_BY_VERSION[protocolVersion] = ids;
        }
    }

    private final ConnectionState state;
    private final PacketDirection direction;
    private final int staticId;
    /**
     * The declared packet ids and the protocol versions they were introduced in. Empty if the packet has a static id.
     */
    private final VersionedId[] versionedIds;

    MCPackets(final ConnectionState state, final PacketDirection direction, final int... packetIds) {
        this.state = state;
        this.direction = direction;

        if (packetIds.length == 1) {
            this.staticId = packetIds[0];
            this.versionedIds = new VersionedId[0];
        } else {
            if (packetIds.length % 2 != 0) throw new IllegalStateException("Packet id count has to be a multiple of 2");
            this.staticId = -1;
            this.versionedIds = new VersionedId[packetIds.length / 2];
            for (int i = 0; i < this.versionedIds.length; i++) {
                this.versionedIds[i] = new VersionedId(packetIds[i * 2], packetIds[i * 2 + 1]);
            }
        }
    }

    public ConnectionState getState() {
        return this.state;
    }

    public PacketDirection getDirection() {
        return this.direction;
    }

    public int getId(final int protocolVersion) {
        if (this.staticId != -1) return this.staticId;
        if (protocolVersion < 0 || protocolVersion >= IDS_BY_VERSION.length) return -1;
        final int[] ids = IDS_BY_VERSION[protocolVersion];
        return ids == null ? -1 : ids[this.ordinal()];
    }

    public static MCPackets getPacket(final ConnectionState state, final PacketDirection direction, final int protocolVersion, final int packetId) {
        for (final MCPackets packet : PACKETS_BY_STATE_AND_DIRECTION[lookupIndex(state, direction)]) {
            if (packet.getId(protocolVersion) == packetId) return packet;
        }
        return null;
    }

    private static int lookupIndex(final ConnectionState state, final PacketDirection direction) {
        return state.ordinal() * DIRECTION_COUNT + direction.ordinal();
    }

    /**
     * @return newest id up to the given protocol version, or -1 if not found
     */
    private int calculateId(final int protocolVersion) {
        if (this.staticId != -1) return this.staticId;

        int id = -1;
        int newestVersion = -1;
        for (final VersionedId versionedId : this.versionedIds) {
            if (versionedId.protocolVersion <= protocolVersion && versionedId.protocolVersion >= newestVersion) {
                newestVersion = versionedId.protocolVersion;
                id = versionedId.packetId;
            }
        }
        return id;
    }

    private static final class VersionedId {
        private final int protocolVersion;
        private final int packetId;

        private VersionedId(final int protocolVersion, final int packetId) {
            this.protocolVersion = protocolVersion;
            this.packetId = packetId;
        }
    }

}
