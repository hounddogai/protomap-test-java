package com.acme.finance.credit.covenant.rollup;

public final class CovenantBaselines {
    private CovenantBaselines() {}

    /** Starts a covenant baseline in status proposed. */
    public static CovenantBaseline newCovenantBaseline(String code, String name) {
        return new CovenantBaseline(code, name, 0.0, "", 0.0, 0.0, 0, 0.0, CovenantBaselineStatus.PROPOSED);
    }
}
