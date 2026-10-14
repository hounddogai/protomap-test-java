package com.acme.finance.taxops.nexus.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class NexusScheduleEngines {
    private NexusScheduleEngines() {}

    public static NexusScheduleEngine defaultNexusScheduleEngine() {
        return new NexusScheduleEngine(
                new ArrayList<>(List.of(
                        new RoundingNexusScheduleAdjuster(0.1),
                        new PercentNexusScheduleAdjuster(-20.8),
                        new MinimumNexusScheduleAdjuster(27.4),
                        new NexusScheduleFloorValueOffsetAdjuster(0.72))),
                new ArrayList<>(),
                0.8,
                12841.6);
    }
}
