package com.acme.finance.revrec.schedule.pendingschedulebatch;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BatchedScheduleClaimWorkflows {
    private BatchedScheduleClaimWorkflows() {}

    public static BatchedScheduleClaimService newBatchedScheduleClaimService(BatchedScheduleClaimStore store, Clock clock, Registry flags) {
        return new BatchedScheduleClaimService(
                store,
                BatchedScheduleClaimRules.defaultBatchedScheduleClaimValidator(),
                clock,
                new ArrayList<>(),
                BatchedScheduleClaimEngines.defaultBatchedScheduleClaimEngine(flags));
    }
}
