package com.acme.finance.credit.covenant.target;

public final class CovenantVariances {
    private CovenantVariances() {}

    /** Starts a covenant variance in status idle. */
    public static CovenantVariance newCovenantVariance(String code, String title) {
        return new CovenantVariance(code, title, "", 0, 0.0, 0, "", 0, 0, CovenantVarianceStatus.IDLE);
    }
}
