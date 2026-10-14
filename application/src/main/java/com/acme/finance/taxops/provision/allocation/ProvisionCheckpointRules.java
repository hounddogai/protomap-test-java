package com.acme.finance.taxops.provision.allocation;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionCheckpointRules {
    private ProvisionCheckpointRules() {}

    public static ProvisionCheckpointValidator defaultProvisionCheckpointValidator() {
        return new ProvisionCheckpointValidator(
                new ArrayList<>(List.of(
                        new ProvisionCheckpointAttemptsRangeRule(64, 86400),
                        new ProvisionCheckpointStartsAtRangeRule(32, 80),
                        new ProvisionCheckpointVisibleGuardRule(80),
                        new ProvisionCheckpointRequiredCodeRule("provision checkpoint needs this field"))));
    }
}
