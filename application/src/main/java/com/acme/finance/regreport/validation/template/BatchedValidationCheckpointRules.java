package com.acme.finance.regreport.validation.template;

import java.util.ArrayList;
import java.util.List;

public final class BatchedValidationCheckpointRules {
    private BatchedValidationCheckpointRules() {}

    public static BatchedValidationCheckpointValidator defaultBatchedValidationCheckpointValidator() {
        return new BatchedValidationCheckpointValidator(
                new ArrayList<>(List.of(
                        new BatchedValidationCheckpointCodeLengthRule(16),
                        new BatchedValidationCheckpointTitleLengthRule(120),
                        new BatchedValidationCheckpointFiscalPeriodLengthRule(1000),
                        new BatchedValidationCheckpointRequiredCategoryRule("batched validation checkpoint needs a value"))));
    }
}
