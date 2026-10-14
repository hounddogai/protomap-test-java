package com.acme.finance.credit.rating.agreement;

import java.util.ArrayList;
import java.util.List;

public final class PendingRatingRequestRules {
    private PendingRatingRequestRules() {}

    public static PendingRatingRequestValidator defaultPendingRatingRequestValidator() {
        return new PendingRatingRequestValidator(
                new ArrayList<>(List.of(
                        new PendingRatingRequestRequiredRegionRule("pending rating request needs this field"),
                        new PendingRatingRequestCodePrefixRule("X"),
                        new PendingRatingRequestCodeLengthRule(16),
                        new PendingRatingRequestRegionLengthRule(255),
                        new PendingRatingRequestAllowedNameRule(new ArrayList<>(List.of("lenient", "batched"))))));
    }
}
