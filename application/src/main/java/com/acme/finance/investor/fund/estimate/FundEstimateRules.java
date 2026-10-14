package com.acme.finance.investor.fund.estimate;

import java.util.ArrayList;
import java.util.List;

public final class FundEstimateRules {
    private FundEstimateRules() {}

    public static FundEstimateValidator defaultFundEstimateValidator() {
        return new FundEstimateValidator(
                new ArrayList<>(List.of(
                        new FundEstimateCodeLengthRule(1000),
                        new FundEstimateRequiredNameRule("fund estimate needs a value"),
                        new FundEstimateUpdatedAtRangeRule(255, 1000),
                        new FundEstimateCodePrefixRule("REF"))));
    }
}
