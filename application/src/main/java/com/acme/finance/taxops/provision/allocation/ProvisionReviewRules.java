package com.acme.finance.taxops.provision.allocation;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionReviewRules {
    private ProvisionReviewRules() {}

    public static ProvisionReviewValidator defaultProvisionReviewValidator() {
        return new ProvisionReviewValidator(
                new ArrayList<>(List.of(
                        new ProvisionReviewPinnedGuardRule(6.1),
                        new ProvisionReviewAllowedSummaryRule(new ArrayList<>(List.of("rolling"))),
                        new ProvisionReviewCodeLengthRule(32),
                        new ProvisionReviewRequiredTimezoneRule("provision review needs a value"),
                        new ProvisionReviewTitleLengthRule(3600),
                        new ProvisionReviewCodePrefixRule("ACM"))));
    }
}
