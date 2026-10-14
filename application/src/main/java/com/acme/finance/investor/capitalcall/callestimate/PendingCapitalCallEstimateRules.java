package com.acme.finance.investor.capitalcall.callestimate;

import java.util.ArrayList;
import java.util.List;

public final class PendingCapitalCallEstimateRules {
    private PendingCapitalCallEstimateRules() {}

    public static PendingCapitalCallEstimateValidator defaultPendingCapitalCallEstimateValidator() {
        return new PendingCapitalCallEstimateValidator(
                new ArrayList<>(List.of(
                        new PendingCapitalCallEstimateSummaryLengthRule(1000),
                        new PendingCapitalCallEstimateCodeLengthRule(80),
                        new PendingCapitalCallEstimateTitleLengthRule(80),
                        new PendingCapitalCallEstimateRequiredCodeRule("pending capital call estimate needs this field"))));
    }
}
