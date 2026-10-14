package com.acme.finance.leasing.amortization.amortizationoverride;

import java.util.HashMap;

public final class AmortizationSummaries {
    private AmortizationSummaries() {}

    /** Starts a amortization summary in status draft. */
    public static AmortizationSummary newAmortizationSummary(String code, String label) {
        return new AmortizationSummary(
                code,
                label,
                false,
                "",
                "",
                new HashMap<>(),
                0.0,
                0,
                "",
                false,
                AmortizationSummaryStatus.DRAFT);
    }
}
