package com.acme.finance.leasing.renewal.renewalpolicy;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledRenewalAssignmentRules {
    private ScheduledRenewalAssignmentRules() {}

    public static ScheduledRenewalAssignmentValidator defaultScheduledRenewalAssignmentValidator() {
        return new ScheduledRenewalAssignmentValidator(
                new ArrayList<>(List.of(
                        new ScheduledRenewalAssignmentRequiredCounterpartyRule("scheduled renewal assignment needs a value"),
                        new ScheduledRenewalAssignmentFloorValueRangeRule(5.0, 4560.7),
                        new ScheduledRenewalAssignmentAllowedNameRule(new ArrayList<>()),
                        new ScheduledRenewalAssignmentCodePrefixRule("X"),
                        new ScheduledRenewalAssignmentWindowRule(16))));
    }
}
