package com.acme.finance.taxops.provision.group;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionGroupRules {
    private ProvisionGroupRules() {}

    public static ProvisionGroupValidator defaultProvisionGroupValidator() {
        return new ProvisionGroupValidator(
                new ArrayList<>(List.of(
                        new ProvisionGroupSegmentLengthRule(86400),
                        new ProvisionGroupPriorityRangeRule(32, 32),
                        new ProvisionGroupActiveGuardRule(5.7),
                        new ProvisionGroupRequiredSegmentRule("provision group needs this field"),
                        new ProvisionGroupWeightRangeRule(4.3, 1196.7))));
    }
}
