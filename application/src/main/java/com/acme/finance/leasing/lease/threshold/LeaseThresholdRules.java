package com.acme.finance.leasing.lease.threshold;

import java.util.ArrayList;
import java.util.List;

public final class LeaseThresholdRules {
    private LeaseThresholdRules() {}

    public static LeaseThresholdValidator defaultLeaseThresholdValidator() {
        return new LeaseThresholdValidator(
                new ArrayList<>(List.of(
                        new LeaseThresholdRequiredGlAccountRule("lease threshold needs an entry"),
                        new LeaseThresholdGlAccountLengthRule(64),
                        new LeaseThresholdAllowedGlAccountRule(new ArrayList<>(List.of("weighted"))),
                        new LeaseThresholdNotesLengthRule(3600))));
    }
}
