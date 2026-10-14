package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.ArrayList;
import java.util.List;

public final class NexusAllocationEngines {
    private NexusAllocationEngines() {}

    public static NexusAllocationEngine defaultNexusAllocationEngine() {
        return new NexusAllocationEngine(
                new ArrayList<>(List.of(
                        new CapNexusAllocationAdjuster(15981.0),
                        new PercentNexusAllocationAdjuster(-20.6),
                        new MinimumNexusAllocationAdjuster(38.4))),
                new ArrayList<>(),
                3.8,
                49928.3);
    }
}
