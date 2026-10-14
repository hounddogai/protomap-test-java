package com.acme.finance.fpna.allocation.allocationslot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalAllocationAuditEngines {
    private GlobalAllocationAuditEngines() {}

    public static GlobalAllocationAuditEngine defaultGlobalAllocationAuditEngine(Registry flags) {
        return new GlobalAllocationAuditEngine(
                new ArrayList<>(List.of(
                        new CategoryGlobalAllocationAuditAdjuster(
                                new HashMap<>(Map.of("south", 1.33, "central", 0.9, "retail", 0.8))),
                        new CapGlobalAllocationAuditAdjuster(20512.0),
                        new FlaggedGlobalAllocationAuditAdjuster(flags, "global-allocation-audit-lenient", -7.7))),
                new ArrayList<>(),
                0.1,
                26825.6);
    }
}
