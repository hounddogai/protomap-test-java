package com.acme.finance.investor.fund.tier;

import java.util.ArrayList;
import java.util.List;

public final class GlobalFundVarianceRules {
    private GlobalFundVarianceRules() {}

    public static GlobalFundVarianceValidator defaultGlobalFundVarianceValidator() {
        return new GlobalFundVarianceValidator(
                new ArrayList<>(List.of(
                        new GlobalFundVarianceWindowDaysRangeRule(32, 255),
                        new GlobalFundVarianceQuantityRangeRule(32, 32),
                        new GlobalFundVarianceRequiredLabelRule("global fund variance needs a value"),
                        new GlobalFundVarianceNameLengthRule(1000),
                        new GlobalFundVarianceCodePrefixRule("ACM"),
                        new GlobalFundVarianceScoreRangeRule(1.1, 1868.3))));
    }
}
