package com.acme.finance.closeops.elimination.slot;

public final class StrictEliminationTargets {
    private StrictEliminationTargets() {}

    /** Starts a strict elimination target in status proposed. */
    public static StrictEliminationTarget newStrictEliminationTarget(String code, String title) {
        return new StrictEliminationTarget(
                code,
                title,
                0,
                0.0,
                "",
                0,
                "",
                0,
                0,
                0,
                StrictEliminationTargetStatus.PROPOSED);
    }
}
