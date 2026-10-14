package com.acme.finance.credit.covenant.rollup;

public final class CovenantRollups {
    private CovenantRollups() {}

    /** Starts a covenant rollup in status open. */
    public static CovenantRollup newCovenantRollup(String code, String name) {
        return new CovenantRollup(code, name, "", 0.0, 0.0, "", CovenantRollupStatus.OPEN);
    }
}
