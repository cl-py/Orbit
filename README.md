

<div align="center" display="flex">

![C](https://img.shields.io/badge/c-%2300599C.svg?style=for-the-badge&logo=c&logoColor=white)
![Espressif](https://img.shields.io/badge/espressif-%23E7352C.svg?style=for-the-badge&logo=espressif&logoColor=white)
![TypeScript](https://img.shields.io/badge/typescript-%23007ACC.svg?style=for-the-badge&logo=typescript&logoColor=white)

</div>

--- 

# Orbit

**Orbit** (Observational Relay for Background In-game Tracking) is a Minecraft mod that lets you step away from the game without missing what happens in it. Instead of waiting at the screen for a timed event, like a crop finishing, a farm filling up, or a mob spawner producing, you can leave the game running AFK and get a notification on your phone the moment it happens.

A TypeScript API layer polls event data from the Minecraft API and forwards it to an ESP32, which processes the incoming data, assigns each event a priority, and decides what gets sent to you.

By moving the waiting from your screen to your phone, Orbit frees you up for real-life tasks while keeping you in the loop on your in-game progress.

## Features

- **Real-time event tracking:** Monitors in-game Minecraft events such as crop growth, farm output, and spawner activity
- **Priority-based SMS alerts:** Notifications are forwarded to your phone based on each event's priority
- **RTOS-driven scheduling:** The ESP32 schedules tasks by priority and handles incoming events, so high-priority alerts are processed first and stay responsive

## Tracked Events

- Grown Crops
- Day/Night Cycles
- Health Loss and Recovery
- Mod Count and Distribution

## Usage
TBD