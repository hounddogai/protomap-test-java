package com.acme.finance.credit.collateral.collateralthreshold;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BatchedCollateralBaselineWorkflows {
    private BatchedCollateralBaselineWorkflows() {}

    public static BatchedCollateralBaselineManager newBatchedCollateralBaselineManager(BatchedCollateralBaselineStore store, Clock clock) {
        return new BatchedCollateralBaselineManager(
                store,
                BatchedCollateralBaselineRules.defaultBatchedCollateralBaselineValidator(),
                clock,
                new ArrayList<>());
    }
}
