package com.acme.finance.cashmgmt.pool.audit;

public final class WeightedPoolAgreements {
    private WeightedPoolAgreements() {}

    /** Starts a weighted pool agreement in status new. */
    public static WeightedPoolAgreement newWeightedPoolAgreement(String code, String label) {
        return new WeightedPoolAgreement(code, label, 0, false, 0.0, 0.0, WeightedPoolAgreementStatus.NEW);
    }
}
