package com.acme.finance.credit.collateral.estimate;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CollateralRequestWorkflows {
    private CollateralRequestWorkflows() {}

    public static CollateralRequestManager newCollateralRequestManager(CollateralRequestStore store, Clock clock, Registry flags) {
        return new CollateralRequestManager(
                store,
                CollateralRequestRules.defaultCollateralRequestValidator(),
                clock,
                new ArrayList<>(),
                CollateralRequestEngines.defaultCollateralRequestEngine(flags));
    }
}
