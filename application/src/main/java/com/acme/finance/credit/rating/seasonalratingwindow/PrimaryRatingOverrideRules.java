package com.acme.finance.credit.rating.seasonalratingwindow;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryRatingOverrideRules {
    private PrimaryRatingOverrideRules() {}

    public static PrimaryRatingOverrideValidator defaultPrimaryRatingOverrideValidator() {
        return new PrimaryRatingOverrideValidator(
                new ArrayList<>(List.of(
                        new PrimaryRatingOverrideDurationMinutesRangeRule(32, 3600),
                        new PrimaryRatingOverrideTenorDaysRangeRule(80, 255),
                        new PrimaryRatingOverrideGlAccountLengthRule(16),
                        new PrimaryRatingOverrideRequiredCodeRule("primary rating override needs this field"),
                        new PrimaryRatingOverrideNameLengthRule(16),
                        new PrimaryRatingOverrideRetriesRangeRule(64, 80))));
    }
}
