package com.acme.finance.taxops.provision.profile;

import java.util.ArrayList;
import java.util.List;

public final class PendingProvisionCycleRules {
    private PendingProvisionCycleRules() {}

    public static PendingProvisionCycleValidator defaultPendingProvisionCycleValidator() {
        return new PendingProvisionCycleValidator(
                new ArrayList<>(List.of(
                        new PendingProvisionCycleReviewerLengthRule(80),
                        new PendingProvisionCycleCodeLengthRule(32),
                        new PendingProvisionCycleTitleLengthRule(3600))));
    }
}
