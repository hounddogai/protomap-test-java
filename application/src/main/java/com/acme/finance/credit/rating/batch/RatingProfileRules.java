package com.acme.finance.credit.rating.batch;

import java.util.ArrayList;
import java.util.List;

public final class RatingProfileRules {
    private RatingProfileRules() {}

    public static RatingProfileValidator defaultRatingProfileValidator() {
        return new RatingProfileValidator(
                new ArrayList<>(List.of(
                        new RatingProfileRequiredCodeRule("rating profile needs an entry"),
                        new RatingProfileInterestRateRangeRule(6.4, 3979.2),
                        new RatingProfileTitleLengthRule(3600),
                        new RatingProfileRegionLengthRule(16))));
    }
}
