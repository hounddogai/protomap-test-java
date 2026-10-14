package com.acme.finance.credit.rating.entry;

import java.util.ArrayList;
import java.util.List;

public final class PendingRatingProfileRules {
    private PendingRatingProfileRules() {}

    public static PendingRatingProfileValidator defaultPendingRatingProfileValidator() {
        return new PendingRatingProfileValidator(
                new ArrayList<>(List.of(
                        new PendingRatingProfileRequiredNameRule("pending rating profile needs this field"),
                        new PendingRatingProfileRequiredCodeRule("pending rating profile needs this field"),
                        new PendingRatingProfileSourceLengthRule(80),
                        new PendingRatingProfileTagsLimitRule(86400, new ArrayList<>(List.of("scheduled"))),
                        new PendingRatingProfileNameLengthRule(255),
                        new PendingRatingProfileCodeLengthRule(32))));
    }
}
