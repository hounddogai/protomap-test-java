package com.acme.finance.credit.collateral.collateralcycle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CollateralReservationWorkflows {
    private CollateralReservationWorkflows() {}

    public static CollateralReservationManager newCollateralReservationManager(CollateralReservationStore store, Clock clock, Registry flags) {
        return new CollateralReservationManager(
                store,
                CollateralReservationRules.defaultCollateralReservationValidator(),
                clock,
                new ArrayList<>(),
                CollateralReservationEngines.defaultCollateralReservationEngine(flags));
    }
}
