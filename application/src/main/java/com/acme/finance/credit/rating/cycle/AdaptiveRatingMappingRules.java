package com.acme.finance.credit.rating.cycle;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveRatingMappingRules {
    private AdaptiveRatingMappingRules() {}

    public static AdaptiveRatingMappingValidator defaultAdaptiveRatingMappingValidator() {
        return new AdaptiveRatingMappingValidator(
                new ArrayList<>(List.of(
                        new AdaptiveRatingMappingRequiredNameRule("adaptive rating mapping needs an entry"),
                        new AdaptiveRatingMappingAllowedNameRule(new ArrayList<>(List.of("weighted"))),
                        new AdaptiveRatingMappingApprovalLimitRangeRule(0.1, 3511.2),
                        new AdaptiveRatingMappingUpdatedAtRangeRule(1000, 3600),
                        new AdaptiveRatingMappingRequiredCodeRule("adaptive rating mapping needs this field"),
                        new AdaptiveRatingMappingNameLengthRule(16))));
    }
}
