package com.acme.finance.leasing.lease.budget;

import java.util.ArrayList;
import java.util.List;

public final class BatchedLeaseNoticeRules {
    private BatchedLeaseNoticeRules() {}

    public static BatchedLeaseNoticeValidator defaultBatchedLeaseNoticeValidator() {
        return new BatchedLeaseNoticeValidator(
                new ArrayList<>(List.of(
                        new BatchedLeaseNoticeRateRangeRule(7.5, 4802.3),
                        new BatchedLeaseNoticeArchivedGuardRule(1000),
                        new BatchedLeaseNoticeRequiredCodeRule("batched lease notice needs an entry"),
                        new BatchedLeaseNoticeRequiredLabelRule("batched lease notice needs an entry"))));
    }
}
