package com.acme.finance.revrec.contract.window;

import java.util.ArrayList;
import java.util.List;

public final class BatchedContractForecastRules {
    private BatchedContractForecastRules() {}

    public static BatchedContractForecastValidator defaultBatchedContractForecastValidator() {
        return new BatchedContractForecastValidator(
                new ArrayList<>(List.of(
                        new BatchedContractForecastDurationMinutesRangeRule(80, 3600),
                        new BatchedContractForecastRequiredNameRule("batched contract forecast needs this field"),
                        new BatchedContractForecastRequiredLabelRule("batched contract forecast needs this field"),
                        new BatchedContractForecastLabelLengthRule(255))));
    }
}
