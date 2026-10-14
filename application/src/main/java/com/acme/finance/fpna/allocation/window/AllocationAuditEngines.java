package com.acme.finance.fpna.allocation.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationAuditEngines {
    private AllocationAuditEngines() {}

    public static AllocationAuditEngine defaultAllocationAuditEngine() {
        return new AllocationAuditEngine(
                new ArrayList<>(List.of(
                        new RoundingAllocationAuditAdjuster(1.0),
                        new TitleAllocationAuditAdjuster(new HashMap<>(Map.of("east", 0.82, "south", 1.07))),
                        new PercentAllocationAuditAdjuster(-21.6),
                        new AllocationAuditVersionOffsetAdjuster(0.67))),
                new ArrayList<>(),
                3.3,
                62849.8);
    }
}
