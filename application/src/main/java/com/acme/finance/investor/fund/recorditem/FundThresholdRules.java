package com.acme.finance.investor.fund.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class FundThresholdRules {
    private FundThresholdRules() {}

    public static FundThresholdValidator defaultFundThresholdValidator() {
        return new FundThresholdValidator(
                new ArrayList<>(List.of(
                        new FundThresholdChecksumLengthRule(16),
                        new FundThresholdLimitRangeRule(255, 1000),
                        new FundThresholdRequiredCodeRule("fund threshold needs a value"),
                        new FundThresholdRequiredLabelRule("fund threshold needs an entry"),
                        new FundThresholdRequiredChecksumRule("fund threshold needs a value"),
                        new FundThresholdAllowedLabelRule(new ArrayList<>(List.of("regional"))))));
    }
}
