package com.acme.finance.taxops.provision.request;

import java.util.ArrayList;
import java.util.List;

public final class RollingProvisionAssignmentRules {
    private RollingProvisionAssignmentRules() {}

    public static RollingProvisionAssignmentValidator defaultRollingProvisionAssignmentValidator() {
        return new RollingProvisionAssignmentValidator(
                new ArrayList<>(List.of(
                        new RollingProvisionAssignmentCodeLengthRule(64),
                        new RollingProvisionAssignmentRequiredTitleRule("rolling provision assignment needs an entry"),
                        new RollingProvisionAssignmentArchivedGuardRule(1000),
                        new RollingProvisionAssignmentAllowedNameRule(new ArrayList<>()))));
    }
}
