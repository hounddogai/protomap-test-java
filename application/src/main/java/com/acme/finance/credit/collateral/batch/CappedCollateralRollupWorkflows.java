package com.acme.finance.credit.collateral.batch;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CappedCollateralRollupWorkflows {
    private CappedCollateralRollupWorkflows() {}

    public static CappedCollateralRollupWorkflow newCappedCollateralRollupWorkflow(CappedCollateralRollupStore store, Clock clock) {
        return new CappedCollateralRollupWorkflow(
                store,
                CappedCollateralRollupRules.defaultCappedCollateralRollupValidator(),
                clock,
                new ArrayList<>());
    }
}
