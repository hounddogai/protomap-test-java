package com.acme.finance.taxops.provision.agreement;

import java.util.ArrayList;
import java.util.List;

public final class PendingProvisionCheckpointRules {
    private PendingProvisionCheckpointRules() {}

    public static PendingProvisionCheckpointValidator defaultPendingProvisionCheckpointValidator() {
        return new PendingProvisionCheckpointValidator(
                new ArrayList<>(List.of(
                        new PendingProvisionCheckpointDescriptionLengthRule(32),
                        new PendingProvisionCheckpointRequiredDescriptionRule("pending provision checkpoint needs this field"),
                        new PendingProvisionCheckpointLimitRangeRule(80, 1000),
                        new PendingProvisionCheckpointCodePrefixRule("X"))));
    }
}
