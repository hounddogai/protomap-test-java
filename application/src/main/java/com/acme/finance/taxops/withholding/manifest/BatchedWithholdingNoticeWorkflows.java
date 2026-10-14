package com.acme.finance.taxops.withholding.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BatchedWithholdingNoticeWorkflows {
    private BatchedWithholdingNoticeWorkflows() {}

    public static BatchedWithholdingNoticeCoordinator newBatchedWithholdingNoticeCoordinator(BatchedWithholdingNoticeStore store, Clock clock) {
        return new BatchedWithholdingNoticeCoordinator(
                store,
                BatchedWithholdingNoticeRules.defaultBatchedWithholdingNoticeValidator(),
                clock,
                new ArrayList<>());
    }
}
