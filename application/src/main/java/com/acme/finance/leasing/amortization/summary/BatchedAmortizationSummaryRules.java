package com.acme.finance.leasing.amortization.summary;

import java.util.ArrayList;
import java.util.List;

public final class BatchedAmortizationSummaryRules {
    private BatchedAmortizationSummaryRules() {}

    public static BatchedAmortizationSummaryValidator defaultBatchedAmortizationSummaryValidator() {
        return new BatchedAmortizationSummaryValidator(
                new ArrayList<>(List.of(
                        new BatchedAmortizationSummaryLabelLengthRule(32),
                        new BatchedAmortizationSummaryAllowedLabelRule(new ArrayList<>(List.of("global", "manual"))),
                        new BatchedAmortizationSummaryRequiredCountryRule("batched amortization summary needs this field"))));
    }
}
