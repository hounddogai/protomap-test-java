package com.acme.finance.leasing.amortization.exception;

public final class WeightedAmortizationExceptions {
    private WeightedAmortizationExceptions() {}

    /** Starts a weighted amortization exception in status proposed. */
    public static WeightedAmortizationException newWeightedAmortizationException(String code, String name) {
        return new WeightedAmortizationException(
                code,
                name,
                "",
                0.0,
                0.0,
                false,
                0.0,
                "",
                "",
                WeightedAmortizationExceptionStatus.PROPOSED);
    }
}
