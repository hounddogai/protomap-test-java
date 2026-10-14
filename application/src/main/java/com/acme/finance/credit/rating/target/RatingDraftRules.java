package com.acme.finance.credit.rating.target;

import java.util.ArrayList;
import java.util.List;

public final class RatingDraftRules {
    private RatingDraftRules() {}

    public static RatingDraftValidator defaultRatingDraftValidator() {
        return new RatingDraftValidator(
                new ArrayList<>(List.of(
                        new RatingDraftAllowedChannelRule(new ArrayList<>(List.of("weighted", "scheduled", "tiered"))),
                        new RatingDraftLabelLengthRule(16),
                        new RatingDraftCodePrefixRule("OPS"),
                        new RatingDraftBookingDateRangeRule(3600, 86400),
                        new RatingDraftCodeLengthRule(120))));
    }
}
