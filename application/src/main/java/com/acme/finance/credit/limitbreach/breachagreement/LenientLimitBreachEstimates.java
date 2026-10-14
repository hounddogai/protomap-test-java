package com.acme.finance.credit.limitbreach.breachagreement;

public final class LenientLimitBreachEstimates {
    private LenientLimitBreachEstimates() {}

    /** Starts a lenient limit breach estimate in status open. */
    public static LenientLimitBreachEstimate newLenientLimitBreachEstimate(String code, String label) {
        return new LenientLimitBreachEstimate(code, label, "", 0, 0, "", false, LenientLimitBreachEstimateStatus.OPEN);
    }
}
