package com.acme.finance.fpna.variance.variancebundle;

import java.util.ArrayList;
import java.util.List;

public final class RegionalVarianceReviewRules {
    private RegionalVarianceReviewRules() {}

    public static RegionalVarianceReviewValidator defaultRegionalVarianceReviewValidator() {
        return new RegionalVarianceReviewValidator(
                new ArrayList<>(List.of(
                        new RegionalVarianceReviewCodeLengthRule(16),
                        new RegionalVarianceReviewRequiredTimezoneRule("regional variance review needs an entry"),
                        new RegionalVarianceReviewRequiredCodeRule("regional variance review needs this field"),
                        new RegionalVarianceReviewTimezoneLengthRule(120))));
    }
}
