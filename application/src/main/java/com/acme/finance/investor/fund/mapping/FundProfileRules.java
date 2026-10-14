package com.acme.finance.investor.fund.mapping;

import java.util.ArrayList;
import java.util.List;

public final class FundProfileRules {
    private FundProfileRules() {}

    public static FundProfileValidator defaultFundProfileValidator() {
        return new FundProfileValidator(
                new ArrayList<>(List.of(
                        new FundProfileCodePrefixRule("Q"),
                        new FundProfilePriorityRangeRule(255, 86400),
                        new FundProfileCeilingRangeRule(9.4, 4213.6),
                        new FundProfileRequiredCodeRule("fund profile needs an entry"))));
    }
}
