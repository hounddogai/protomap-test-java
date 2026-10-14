package com.acme.finance.credit.rating.group;

import java.util.ArrayList;
import java.util.List;

public final class RatingGroupRules {
    private RatingGroupRules() {}

    public static RatingGroupValidator defaultRatingGroupValidator() {
        return new RatingGroupValidator(
                new ArrayList<>(List.of(
                        new RatingGroupFloorValueRangeRule(7.0, 3191.6),
                        new RatingGroupWindowDaysRangeRule(16, 32),
                        new RatingGroupRequiredContactEmailRule("rating group needs a value"),
                        new RatingGroupRequiredCodeRule("rating group needs this field"))));
    }
}
