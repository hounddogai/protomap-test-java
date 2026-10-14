package com.acme.finance.credit.rating.ratingwindow;

import java.util.ArrayList;
import java.util.List;

public final class ManualRatingWindowRules {
    private ManualRatingWindowRules() {}

    public static ManualRatingWindowValidator defaultManualRatingWindowValidator() {
        return new ManualRatingWindowValidator(
                new ArrayList<>(List.of(
                        new ManualRatingWindowAllowedCodeRule(new ArrayList<>(List.of("primary"))),
                        new ManualRatingWindowPinnedGuardRule(255),
                        new ManualRatingWindowSequenceRangeRule(16, 80),
                        new ManualRatingWindowCodeLengthRule(80),
                        new ManualRatingWindowLabelLengthRule(255))));
    }
}
