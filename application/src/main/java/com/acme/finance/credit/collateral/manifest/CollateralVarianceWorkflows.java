package com.acme.finance.credit.collateral.manifest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CollateralVarianceWorkflows {
    private CollateralVarianceWorkflows() {}

    public static CollateralVarianceDesk newCollateralVarianceDesk(CollateralVarianceStore store, Clock clock, Registry flags) {
        return new CollateralVarianceDesk(
                store,
                CollateralVarianceRules.defaultCollateralVarianceValidator(),
                clock,
                new ArrayList<>(),
                CollateralVarianceEngines.defaultCollateralVarianceEngine(flags));
    }
}
