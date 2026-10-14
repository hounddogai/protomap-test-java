package com.acme.finance.investor.fund.target;

import java.util.ArrayList;
import java.util.List;

public final class FundGroupRules {
    private FundGroupRules() {}

    public static FundGroupValidator defaultFundGroupValidator() {
        return new FundGroupValidator(
                new ArrayList<>(List.of(
                        new FundGroupTitleLengthRule(1000),
                        new FundGroupRequiredCodeRule("fund group needs this field"),
                        new FundGroupScoreRangeRule(7.7, 1475.5))));
    }
}
