package com.acme.finance.taxops.taxlot.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BatchedTaxLotMetricWorkflows {
    private BatchedTaxLotMetricWorkflows() {}

    public static BatchedTaxLotMetricWorkflow newBatchedTaxLotMetricWorkflow(BatchedTaxLotMetricStore store, Clock clock) {
        return new BatchedTaxLotMetricWorkflow(
                store,
                BatchedTaxLotMetricRules.defaultBatchedTaxLotMetricValidator(),
                clock,
                new ArrayList<>(),
                BatchedTaxLotMetricEngines.defaultBatchedTaxLotMetricEngine());
    }
}
