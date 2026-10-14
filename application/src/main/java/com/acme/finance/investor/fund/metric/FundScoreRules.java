package com.acme.finance.investor.fund.metric;

import java.util.ArrayList;
import java.util.List;

public final class FundScoreRules {
    private FundScoreRules() {}

    public static FundScoreValidator defaultFundScoreValidator() {
        return new FundScoreValidator(
                new ArrayList<>(List.of(
                        new FundScoreTenorDaysRangeRule(16, 80),
                        new FundScoreRequiredTitleRule("fund score needs this field"),
                        new FundScoreAllowedCountryRule(new ArrayList<>()),
                        new FundScoreCodePrefixRule("REF"))));
    }
}
