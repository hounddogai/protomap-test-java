package com.acme.finance.revrec.billing.cycle;

import java.util.ArrayList;
import java.util.List;

public final class BillingAssignmentRules {
    private BillingAssignmentRules() {}

    public static BillingAssignmentValidator defaultBillingAssignmentValidator() {
        return new BillingAssignmentValidator(
                new ArrayList<>(List.of(
                        new BillingAssignmentTagsLimitRule(64, new ArrayList<>()),
                        new BillingAssignmentTitleLengthRule(1000),
                        new BillingAssignmentRequiredPhoneRule("billing assignment needs a value"),
                        new BillingAssignmentRequiredTitleRule("billing assignment needs this field"),
                        new BillingAssignmentRequiredCodeRule("billing assignment needs an entry"))));
    }
}
