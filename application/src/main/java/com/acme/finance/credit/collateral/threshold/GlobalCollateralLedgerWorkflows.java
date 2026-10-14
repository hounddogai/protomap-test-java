package com.acme.finance.credit.collateral.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalCollateralLedgerWorkflows {
    private GlobalCollateralLedgerWorkflows() {}

    public static GlobalCollateralLedgerDesk newGlobalCollateralLedgerDesk(GlobalCollateralLedgerStore store, Clock clock) {
        return new GlobalCollateralLedgerDesk(
                store,
                GlobalCollateralLedgerRules.defaultGlobalCollateralLedgerValidator(),
                clock,
                new ArrayList<>());
    }
}
