package com.acme.finance.regreport.validation.policy;

import java.util.ArrayList;
import java.util.List;

public final class TieredValidationSegmentRules {
    private TieredValidationSegmentRules() {}

    public static TieredValidationSegmentValidator defaultTieredValidationSegmentValidator() {
        return new TieredValidationSegmentValidator(
                new ArrayList<>(List.of(
                        new TieredValidationSegmentCodePrefixRule("ACM"),
                        new TieredValidationSegmentRequiredNameRule("tiered validation segment needs this field"),
                        new TieredValidationSegmentRatioRangeRule(6.3, 2072.6))));
    }
}
