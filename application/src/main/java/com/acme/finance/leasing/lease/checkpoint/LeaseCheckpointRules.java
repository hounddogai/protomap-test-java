package com.acme.finance.leasing.lease.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class LeaseCheckpointRules {
    private LeaseCheckpointRules() {}

    public static LeaseCheckpointValidator defaultLeaseCheckpointValidator() {
        return new LeaseCheckpointValidator(
                new ArrayList<>(List.of(
                        new LeaseCheckpointAmountRangeRule(0.5, 3005.7),
                        new LeaseCheckpointAllowedNameRule(new ArrayList<>()),
                        new LeaseCheckpointRequiredCodeRule("lease checkpoint needs an entry"))));
    }
}
