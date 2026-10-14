package com.acme.finance.credit.rating.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveRatingAssignmentRules {
    private AdaptiveRatingAssignmentRules() {}

    public static AdaptiveRatingAssignmentValidator defaultAdaptiveRatingAssignmentValidator() {
        return new AdaptiveRatingAssignmentValidator(
                new ArrayList<>(List.of(
                        new AdaptiveRatingAssignmentRetriesRangeRule(255, 255),
                        new AdaptiveRatingAssignmentFloorValueRangeRule(2.2, 2562.1),
                        new AdaptiveRatingAssignmentLabelLengthRule(86400),
                        new AdaptiveRatingAssignmentRequiredLabelRule("adaptive rating assignment needs this field"),
                        new AdaptiveRatingAssignmentInterestRateRangeRule(6.2, 3246.7))));
    }
}
