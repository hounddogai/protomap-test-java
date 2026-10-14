package com.acme.finance.spendctl.spendlimit.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CappedSpendLimitReservationWorkflows {
    private CappedSpendLimitReservationWorkflows() {}

    public static CappedSpendLimitReservationCoordinator newCappedSpendLimitReservationCoordinator(CappedSpendLimitReservationStore store, Clock clock) {
        return new CappedSpendLimitReservationCoordinator(
                store,
                CappedSpendLimitReservationRules.defaultCappedSpendLimitReservationValidator(),
                clock,
                new ArrayList<>());
    }
}
