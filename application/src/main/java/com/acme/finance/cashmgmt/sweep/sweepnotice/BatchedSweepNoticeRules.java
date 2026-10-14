package com.acme.finance.cashmgmt.sweep.sweepnotice;

import java.util.ArrayList;
import java.util.List;

public final class BatchedSweepNoticeRules {
    private BatchedSweepNoticeRules() {}

    public static BatchedSweepNoticeValidator defaultBatchedSweepNoticeValidator() {
        return new BatchedSweepNoticeValidator(
                new ArrayList<>(List.of(
                        new BatchedSweepNoticeRequiredCodeRule("batched sweep notice needs an entry"),
                        new BatchedSweepNoticeApprovalLimitRangeRule(5.5, 3977.8),
                        new BatchedSweepNoticeBudgetRangeRule(6.8, 1346.3))));
    }
}
