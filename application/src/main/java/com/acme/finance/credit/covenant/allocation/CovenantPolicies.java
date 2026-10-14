package com.acme.finance.credit.covenant.allocation;

public final class CovenantPolicies {
    private CovenantPolicies() {}

    /** Starts a covenant policy in status idle. */
    public static CovenantPolicy newCovenantPolicy(String code, String name) {
        return new CovenantPolicy(code, name, 0.0, "", 0, false, 0.0, 0.0, 0.0, CovenantPolicyStatus.IDLE);
    }
}
