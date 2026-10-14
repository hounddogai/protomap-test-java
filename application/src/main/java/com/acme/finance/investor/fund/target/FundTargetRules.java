package com.acme.finance.investor.fund.target;

import java.util.ArrayList;
import java.util.List;

public final class FundTargetRules {
    private FundTargetRules() {}

    public static FundTargetValidator defaultFundTargetValidator() {
        return new FundTargetValidator(
                new ArrayList<>(List.of(
                        new FundTargetRequiredLabelRule("fund target needs an entry"),
                        new FundTargetSegmentLengthRule(80),
                        new FundTargetRevisionRangeRule(16, 32),
                        new FundTargetPhoneLengthRule(1000))));
    }
}
