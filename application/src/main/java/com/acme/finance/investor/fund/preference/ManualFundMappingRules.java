package com.acme.finance.investor.fund.preference;

import java.util.ArrayList;
import java.util.List;

public final class ManualFundMappingRules {
    private ManualFundMappingRules() {}

    public static ManualFundMappingValidator defaultManualFundMappingValidator() {
        return new ManualFundMappingValidator(
                new ArrayList<>(List.of(
                        new ManualFundMappingCodePrefixRule("Q"),
                        new ManualFundMappingRegionLengthRule(255),
                        new ManualFundMappingScoreRangeRule(1.7, 3634.3),
                        new ManualFundMappingRequiredLabelRule("manual fund mapping needs a value"),
                        new ManualFundMappingArchivedGuardRule(8.0))));
    }
}
