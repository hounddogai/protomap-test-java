package com.acme.finance.regreport.validation.mapping;

import java.util.ArrayList;
import java.util.List;

public final class RegionalValidationSegmentRules {
    private RegionalValidationSegmentRules() {}

    public static RegionalValidationSegmentValidator defaultRegionalValidationSegmentValidator() {
        return new RegionalValidationSegmentValidator(
                new ArrayList<>(List.of(
                        new RegionalValidationSegmentReviewerLengthRule(120),
                        new RegionalValidationSegmentRequiredNameRule("regional validation segment needs this field"),
                        new RegionalValidationSegmentAllowedOwnerIdRule(new ArrayList<>(List.of("default"))))));
    }
}
