package com.acme.finance.closeops.elimination.window;

import java.util.ArrayList;

public final class EliminationTargets {
    private EliminationTargets() {}

    /** Starts a elimination target in status proposed. */
    public static EliminationTarget newEliminationTarget(String code, String label) {
        return new EliminationTarget(
                code,
                label,
                0,
                "",
                "",
                "",
                0,
                new ArrayList<>(),
                0,
                0.0,
                false,
                EliminationTargetStatus.PROPOSED);
    }
}
