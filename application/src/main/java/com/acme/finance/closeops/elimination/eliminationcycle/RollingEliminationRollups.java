package com.acme.finance.closeops.elimination.eliminationcycle;

public final class RollingEliminationRollups {
    private RollingEliminationRollups() {}

    /** Starts a rolling elimination rollup in status requested. */
    public static RollingEliminationRollup newRollingEliminationRollup(String code, String name) {
        return new RollingEliminationRollup(code, name, 0, 0, "", "", 0, 0, RollingEliminationRollupStatus.REQUESTED);
    }
}
