package com.acme.finance.credit.rating.window;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryRatingWindowRules {
    private PrimaryRatingWindowRules() {}

    public static PrimaryRatingWindowValidator defaultPrimaryRatingWindowValidator() {
        return new PrimaryRatingWindowValidator(
                new ArrayList<>(List.of(
                        new PrimaryRatingWindowRequiredEntityCodeRule("primary rating window needs an entry"),
                        new PrimaryRatingWindowNameLengthRule(86400),
                        new PrimaryRatingWindowRequiredLocaleRule("primary rating window needs this field"))));
    }
}
