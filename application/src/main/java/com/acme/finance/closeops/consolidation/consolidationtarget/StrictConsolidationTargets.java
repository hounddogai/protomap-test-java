package com.acme.finance.closeops.consolidation.consolidationtarget;

public final class StrictConsolidationTargets {
    private StrictConsolidationTargets() {}

    /** Starts a strict consolidation target in status draft. */
    public static StrictConsolidationTarget newStrictConsolidationTarget(String code, String name) {
        return new StrictConsolidationTarget(
                code,
                name,
                0.0,
                0.0,
                0,
                "",
                0.0,
                "",
                "",
                StrictConsolidationTargetStatus.DRAFT);
    }
}
