package com.acme.finance.leasing.lease.threshold;

import java.util.ArrayList;
import java.util.List;

public final class WeightedLeaseProposalRules {
    private WeightedLeaseProposalRules() {}

    public static WeightedLeaseProposalValidator defaultWeightedLeaseProposalValidator() {
        return new WeightedLeaseProposalValidator(
                new ArrayList<>(List.of(
                        new WeightedLeaseProposalCeilingRangeRule(3.1, 460.3),
                        new WeightedLeaseProposalChecksumLengthRule(16),
                        new WeightedLeaseProposalNameLengthRule(64))));
    }
}
