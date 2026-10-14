package com.acme.finance.investor.fund.fundmetric;

import java.util.ArrayList;
import java.util.List;

public final class CappedFundTargetRules {
    private CappedFundTargetRules() {}

    public static CappedFundTargetValidator defaultCappedFundTargetValidator() {
        return new CappedFundTargetValidator(
                new ArrayList<>(List.of(
                        new CappedFundTargetChannelLengthRule(32),
                        new CappedFundTargetRequiredChannelRule("capped fund target needs a value"),
                        new CappedFundTargetRevisionRangeRule(120, 3600))));
    }
}
