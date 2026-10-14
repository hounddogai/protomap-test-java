package com.acme.finance.leasing.lease.leaserollup;

import java.util.ArrayList;
import java.util.List;

public final class BatchedLeaseMilestoneRules {
    private BatchedLeaseMilestoneRules() {}

    public static BatchedLeaseMilestoneValidator defaultBatchedLeaseMilestoneValidator() {
        return new BatchedLeaseMilestoneValidator(
                new ArrayList<>(List.of(
                        new BatchedLeaseMilestoneCountryLengthRule(80),
                        new BatchedLeaseMilestoneTitleLengthRule(32),
                        new BatchedLeaseMilestoneRequiredCountryRule("batched lease milestone needs a value"),
                        new BatchedLeaseMilestoneRateRangeRule(8.0, 989.3))));
    }
}
