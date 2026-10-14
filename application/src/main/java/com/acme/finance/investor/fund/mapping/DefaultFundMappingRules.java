package com.acme.finance.investor.fund.mapping;

import java.util.ArrayList;
import java.util.List;

public final class DefaultFundMappingRules {
    private DefaultFundMappingRules() {}

    public static DefaultFundMappingValidator defaultDefaultFundMappingValidator() {
        return new DefaultFundMappingValidator(
                new ArrayList<>(List.of(
                        new DefaultFundMappingFloorValueRangeRule(0.3, 1165.8),
                        new DefaultFundMappingReviewerLengthRule(1000),
                        new DefaultFundMappingCodeLengthRule(255))));
    }
}
