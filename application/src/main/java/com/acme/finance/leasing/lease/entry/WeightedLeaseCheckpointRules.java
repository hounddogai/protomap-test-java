package com.acme.finance.leasing.lease.entry;

import java.util.ArrayList;
import java.util.List;

public final class WeightedLeaseCheckpointRules {
    private WeightedLeaseCheckpointRules() {}

    public static WeightedLeaseCheckpointValidator defaultWeightedLeaseCheckpointValidator() {
        return new WeightedLeaseCheckpointValidator(
                new ArrayList<>(List.of(
                        new WeightedLeaseCheckpointCodeLengthRule(3600),
                        new WeightedLeaseCheckpointNameLengthRule(32),
                        new WeightedLeaseCheckpointCostRangeRule(5.0, 1602.1),
                        new WeightedLeaseCheckpointRequiredNameRule("weighted lease checkpoint needs an entry"),
                        new WeightedLeaseCheckpointTitleLengthRule(86400),
                        new WeightedLeaseCheckpointCodePrefixRule("X"))));
    }
}
