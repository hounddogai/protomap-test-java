package com.acme.finance.taxops.provision.provisionexception;

import java.util.ArrayList;
import java.util.List;

public final class RegionalProvisionReviewRules {
    private RegionalProvisionReviewRules() {}

    public static RegionalProvisionReviewValidator defaultRegionalProvisionReviewValidator() {
        return new RegionalProvisionReviewValidator(
                new ArrayList<>(List.of(
                        new RegionalProvisionReviewRequiredLabelRule("regional provision review needs a value"),
                        new RegionalProvisionReviewCodeLengthRule(255),
                        new RegionalProvisionReviewAllowedCodeRule(new ArrayList<>(List.of("default", "scheduled"))),
                        new RegionalProvisionReviewRequiredNotesRule("regional provision review needs an entry"),
                        new RegionalProvisionReviewVersionRangeRule(32, 64))));
    }
}
