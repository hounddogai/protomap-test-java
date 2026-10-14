package com.acme.finance.credit.collateral.collateralestimate;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CollateralLedgerWorkflows {
    private CollateralLedgerWorkflows() {}

    public static CollateralLedgerManager newCollateralLedgerManager(CollateralLedgerStore store, Clock clock, Registry flags) {
        return new CollateralLedgerManager(
                store,
                CollateralLedgerRules.defaultCollateralLedgerValidator(),
                clock,
                new ArrayList<>(),
                CollateralLedgerEngines.defaultCollateralLedgerEngine(flags));
    }
}
