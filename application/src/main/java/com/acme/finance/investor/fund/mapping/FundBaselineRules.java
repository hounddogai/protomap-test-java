package com.acme.finance.investor.fund.mapping;

import java.util.ArrayList;
import java.util.List;

public final class FundBaselineRules {
    private FundBaselineRules() {}

    public static FundBaselineValidator defaultFundBaselineValidator() {
        return new FundBaselineValidator(
                new ArrayList<>(List.of(
                        new FundBaselineAmountRangeRule(0.1, 2869.9),
                        new FundBaselineCodeLengthRule(255),
                        new FundBaselineApprovedGuardRule(120))));
    }
}
