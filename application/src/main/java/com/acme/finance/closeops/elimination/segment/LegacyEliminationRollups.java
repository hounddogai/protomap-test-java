package com.acme.finance.closeops.elimination.segment;

public final class LegacyEliminationRollups {
    private LegacyEliminationRollups() {}

    /** Starts a legacy elimination rollup in status new. */
    public static LegacyEliminationRollup newLegacyEliminationRollup(String code, String title) {
        return new LegacyEliminationRollup(code, title, 0.0, 0, "", 0.0, 0, LegacyEliminationRollupStatus.NEW);
    }
}
