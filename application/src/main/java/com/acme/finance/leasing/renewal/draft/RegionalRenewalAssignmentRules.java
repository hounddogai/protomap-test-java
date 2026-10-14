package com.acme.finance.leasing.renewal.draft;

import java.util.ArrayList;
import java.util.List;

public final class RegionalRenewalAssignmentRules {
    private RegionalRenewalAssignmentRules() {}

    public static RegionalRenewalAssignmentValidator defaultRegionalRenewalAssignmentValidator() {
        return new RegionalRenewalAssignmentValidator(
                new ArrayList<>(List.of(
                        new RegionalRenewalAssignmentCodePrefixRule("Q"),
                        new RegionalRenewalAssignmentRequiredNameRule("regional renewal assignment needs an entry"),
                        new RegionalRenewalAssignmentRequiredCodeRule("regional renewal assignment needs an entry"),
                        new RegionalRenewalAssignmentOwnerIdLengthRule(255),
                        new RegionalRenewalAssignmentFloorValueRangeRule(5.8, 3404.0),
                        new RegionalRenewalAssignmentTaxRateRangeRule(9.8, 2435.7))));
    }
}
