package com.acme.finance.investor.nav.slot;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveNavReviewRules {
    private AdaptiveNavReviewRules() {}

    public static AdaptiveNavReviewValidator defaultAdaptiveNavReviewValidator() {
        return new AdaptiveNavReviewValidator(
                new ArrayList<>(List.of(
                        new AdaptiveNavReviewLabelLengthRule(120),
                        new AdaptiveNavReviewContactEmailLengthRule(64),
                        new AdaptiveNavReviewRequiredLabelRule("adaptive nav review needs this field"),
                        new AdaptiveNavReviewCodeLengthRule(255))));
    }
}
