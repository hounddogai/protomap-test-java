package com.acme.finance.credit.creditline.lineassignment;

public final class CreditLineEstimates {
    private CreditLineEstimates() {}

    /** Starts a credit line estimate in status draft. */
    public static CreditLineEstimate newCreditLineEstimate(String code, String name) {
        return new CreditLineEstimate(code, name, 0, 0, 0.0, 0, false, 0, 0.0, CreditLineEstimateStatus.DRAFT);
    }
}
