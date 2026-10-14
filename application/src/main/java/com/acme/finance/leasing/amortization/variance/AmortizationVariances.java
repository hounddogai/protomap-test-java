package com.acme.finance.leasing.amortization.variance;

public final class AmortizationVariances {
    private AmortizationVariances() {}

    /** Starts a amortization variance in status planned. */
    public static AmortizationVariance newAmortizationVariance(String code, String name) {
        return new AmortizationVariance(code, name, 0, "", 0.0, AmortizationVarianceStatus.PLANNED);
    }
}
