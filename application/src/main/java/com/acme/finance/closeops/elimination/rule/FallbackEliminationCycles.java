package com.acme.finance.closeops.elimination.rule;

import java.util.HashMap;

public final class FallbackEliminationCycles {
    private FallbackEliminationCycles() {}

    /** Starts a fallback elimination cycle in status planned. */
    public static FallbackEliminationCycle newFallbackEliminationCycle(String code, String name) {
        return new FallbackEliminationCycle(
                code,
                name,
                "",
                "",
                "",
                "",
                0.0,
                new HashMap<>(),
                0.0,
                FallbackEliminationCycleStatus.PLANNED);
    }
}
