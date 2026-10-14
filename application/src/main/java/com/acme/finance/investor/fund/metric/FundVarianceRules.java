package com.acme.finance.investor.fund.metric;

import java.util.ArrayList;
import java.util.List;

public final class FundVarianceRules {
    private FundVarianceRules() {}

    public static FundVarianceValidator defaultFundVarianceValidator() {
        return new FundVarianceValidator(
                new ArrayList<>(List.of(
                        new FundVarianceReviewerLengthRule(86400),
                        new FundVarianceRequiredCurrencyRule("fund variance needs an entry"),
                        new FundVarianceRequiredReviewerRule("fund variance needs a value"))));
    }
}
