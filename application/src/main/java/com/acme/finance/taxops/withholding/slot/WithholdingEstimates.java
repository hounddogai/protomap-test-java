package com.acme.finance.taxops.withholding.slot;

public final class WithholdingEstimates {
    private WithholdingEstimates() {}

    /** Starts a withholding estimate in status idle. */
    public static WithholdingEstimate newWithholdingEstimate(String code, String name) {
        return new WithholdingEstimate(code, name, 0, false, 0, 0.0, 0, 0, 0.0, 0, WithholdingEstimateStatus.IDLE);
    }
}
