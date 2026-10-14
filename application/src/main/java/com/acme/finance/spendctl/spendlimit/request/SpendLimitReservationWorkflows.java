package com.acme.finance.spendctl.spendlimit.request;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SpendLimitReservationWorkflows {
    private SpendLimitReservationWorkflows() {}

    public static SpendLimitReservationManager newSpendLimitReservationManager(SpendLimitReservationStore store, Clock clock, Registry flags) {
        return new SpendLimitReservationManager(
                store,
                SpendLimitReservationRules.defaultSpendLimitReservationValidator(),
                clock,
                new ArrayList<>(),
                SpendLimitReservationEngines.defaultSpendLimitReservationEngine(flags));
    }
}
