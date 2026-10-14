package com.acme.finance.cashmgmt.sweep.sweepnotice;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BatchedSweepNoticeWorkflows {
    private BatchedSweepNoticeWorkflows() {}

    public static BatchedSweepNoticeCoordinator newBatchedSweepNoticeCoordinator(BatchedSweepNoticeStore store, Clock clock, Registry flags) {
        return new BatchedSweepNoticeCoordinator(
                store,
                BatchedSweepNoticeRules.defaultBatchedSweepNoticeValidator(),
                clock,
                new ArrayList<>(),
                BatchedSweepNoticeEngines.defaultBatchedSweepNoticeEngine(flags));
    }
}
