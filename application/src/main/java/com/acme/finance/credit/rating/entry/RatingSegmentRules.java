package com.acme.finance.credit.rating.entry;

import java.util.ArrayList;
import java.util.List;

public final class RatingSegmentRules {
    private RatingSegmentRules() {}

    public static RatingSegmentValidator defaultRatingSegmentValidator() {
        return new RatingSegmentValidator(
                new ArrayList<>(List.of(
                        new RatingSegmentNameLengthRule(120),
                        new RatingSegmentAllowedNameRule(new ArrayList<>()),
                        new RatingSegmentRequiredCostCenterRule("rating segment needs a value"),
                        new RatingSegmentOwnerIdLengthRule(64),
                        new RatingSegmentRequiredOwnerIdRule("rating segment needs this field"))));
    }
}
