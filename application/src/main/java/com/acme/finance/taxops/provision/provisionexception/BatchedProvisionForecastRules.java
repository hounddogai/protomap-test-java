package com.acme.finance.taxops.provision.provisionexception;

import java.util.ArrayList;
import java.util.List;

public final class BatchedProvisionForecastRules {
    private BatchedProvisionForecastRules() {}

    public static BatchedProvisionForecastValidator defaultBatchedProvisionForecastValidator() {
        return new BatchedProvisionForecastValidator(
                new ArrayList<>(List.of(
                        new BatchedProvisionForecastMarginRangeRule(5.7, 3782.7),
                        new BatchedProvisionForecastCodeLengthRule(1000),
                        new BatchedProvisionForecastRequiredLabelRule("batched provision forecast needs an entry"),
                        new BatchedProvisionForecastValueDateRangeRule(1000, 1000))));
    }
}
