package com.acme.finance.regreport.validation.template;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BatchedValidationCheckpointWorkflows {
    private BatchedValidationCheckpointWorkflows() {}

    public static BatchedValidationCheckpointDesk newBatchedValidationCheckpointDesk(BatchedValidationCheckpointStore store, Clock clock) {
        return new BatchedValidationCheckpointDesk(
                store,
                BatchedValidationCheckpointRules.defaultBatchedValidationCheckpointValidator(),
                clock,
                new ArrayList<>());
    }
}
