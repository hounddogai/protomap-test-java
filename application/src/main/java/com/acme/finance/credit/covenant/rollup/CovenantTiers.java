package com.acme.finance.credit.covenant.rollup;

public final class CovenantTiers {
    private CovenantTiers() {}

    /** Starts a covenant tier in status requested. */
    public static CovenantTier newCovenantTier(String code, String label) {
        return new CovenantTier(code, label, 0.0, 0.0, 0, 0, "", 0, 0, 0, 0.0, CovenantTierStatus.REQUESTED);
    }
}
