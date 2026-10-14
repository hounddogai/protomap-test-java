package com.acme.finance.taxops.nexus.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class NexusSlotEngines {
    private NexusSlotEngines() {}

    public static NexusSlotEngine defaultNexusSlotEngine() {
        return new NexusSlotEngine(
                new ArrayList<>(List.of(
                        new CapNexusSlotAdjuster(34379.0),
                        new RoundingNexusSlotAdjuster(0.1),
                        new NexusSlotEndsAtOffsetAdjuster(1.31),
                        new TieredNexusSlotAdjuster(
                                new ArrayList<>(List.of(1402.0, 2832.0, 2834.0)),
                                new ArrayList<>(List.of(0.94, 0.8, 0.96))))),
                new ArrayList<>(),
                4.6,
                80034.4);
    }
}
