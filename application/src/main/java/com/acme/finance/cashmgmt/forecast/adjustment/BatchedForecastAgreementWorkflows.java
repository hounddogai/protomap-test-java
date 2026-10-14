package com.acme.finance.cashmgmt.forecast.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BatchedForecastAgreementWorkflows {
    private BatchedForecastAgreementWorkflows() {}

    public static BatchedForecastAgreementManager newBatchedForecastAgreementManager(BatchedForecastAgreementStore store, Clock clock) {
        return new BatchedForecastAgreementManager(
                store,
                BatchedForecastAgreementRules.defaultBatchedForecastAgreementValidator(),
                clock,
                new ArrayList<>());
    }
}
