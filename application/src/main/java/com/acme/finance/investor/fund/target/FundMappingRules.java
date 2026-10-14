package com.acme.finance.investor.fund.target;

import java.util.ArrayList;
import java.util.List;

public final class FundMappingRules {
    private FundMappingRules() {}

    public static FundMappingValidator defaultFundMappingValidator() {
        return new FundMappingValidator(
                new ArrayList<>(List.of(
                        new FundMappingRequiredCostCenterRule("fund mapping needs a value"),
                        new FundMappingCodePrefixRule("X"),
                        new FundMappingThresholdRangeRule(5.8, 3182.0))));
    }
}
