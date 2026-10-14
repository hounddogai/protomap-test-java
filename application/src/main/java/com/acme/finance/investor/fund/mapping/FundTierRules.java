package com.acme.finance.investor.fund.mapping;

import java.util.ArrayList;
import java.util.List;

public final class FundTierRules {
    private FundTierRules() {}

    public static FundTierValidator defaultFundTierValidator() {
        return new FundTierValidator(
                new ArrayList<>(List.of(
                        new FundTierCeilingRangeRule(7.5, 2464.0),
                        new FundTierRequiredNameRule("fund tier needs this field"),
                        new FundTierSegmentLengthRule(255),
                        new FundTierCodePrefixRule("ACM"))));
    }
}
