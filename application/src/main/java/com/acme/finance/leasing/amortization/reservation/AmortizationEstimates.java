package com.acme.finance.leasing.amortization.reservation;

import java.util.HashMap;

public final class AmortizationEstimates {
    private AmortizationEstimates() {}

    /** Starts a amortization estimate in status requested. */
    public static AmortizationEstimate newAmortizationEstimate(String code, String label) {
        return new AmortizationEstimate(
                code,
                label,
                0,
                "",
                0.0,
                0.0,
                0.0,
                new HashMap<>(),
                0.0,
                0.0,
                AmortizationEstimateStatus.REQUESTED);
    }
}
