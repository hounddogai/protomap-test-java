package com.acme.finance.spendctl.policybreach.recorditem;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BatchedPolicyBreachRecordWorkflows {
    private BatchedPolicyBreachRecordWorkflows() {}

    public static BatchedPolicyBreachRecordManager newBatchedPolicyBreachRecordManager(BatchedPolicyBreachRecordStore store, Clock clock, Registry flags) {
        return new BatchedPolicyBreachRecordManager(
                store,
                BatchedPolicyBreachRecordRules.defaultBatchedPolicyBreachRecordValidator(),
                clock,
                new ArrayList<>(),
                BatchedPolicyBreachRecordEngines.defaultBatchedPolicyBreachRecordEngine(flags));
    }
}
