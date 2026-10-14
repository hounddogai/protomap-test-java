package com.acme.finance.credit.covenant.preference;

public final class CovenantOverrides {
    private CovenantOverrides() {}

    /** Starts a covenant override in status requested. */
    public static CovenantOverride newCovenantOverride(String code, String label) {
        return new CovenantOverride(code, label, "", 0.0, 0, "", CovenantOverrideStatus.REQUESTED);
    }
}
