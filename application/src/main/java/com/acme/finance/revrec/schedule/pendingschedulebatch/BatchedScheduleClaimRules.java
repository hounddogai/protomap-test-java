package com.acme.finance.revrec.schedule.pendingschedulebatch;

import java.util.ArrayList;
import java.util.List;

public final class BatchedScheduleClaimRules {
    private BatchedScheduleClaimRules() {}

    public static BatchedScheduleClaimValidator defaultBatchedScheduleClaimValidator() {
        return new BatchedScheduleClaimValidator(
                new ArrayList<>(List.of(
                        new BatchedScheduleClaimRequiredNameRule("batched schedule claim needs a value"),
                        new BatchedScheduleClaimRequiredCounterpartyRule("batched schedule claim needs a value"),
                        new BatchedScheduleClaimCodeLengthRule(32),
                        new BatchedScheduleClaimScoreRangeRule(4.2, 1323.3))));
    }
}
