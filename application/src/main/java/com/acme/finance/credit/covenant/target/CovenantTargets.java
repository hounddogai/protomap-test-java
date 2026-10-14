package com.acme.finance.credit.covenant.target;

public final class CovenantTargets {
    private CovenantTargets() {}

    /** Starts a covenant target in status proposed. */
    public static CovenantTarget newCovenantTarget(String code, String name) {
        return new CovenantTarget(code, name, "", 0, 0.0, "", 0.0, 0, CovenantTargetStatus.PROPOSED);
    }
}
