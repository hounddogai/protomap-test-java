package com.acme.finance.cashmgmt.cashposition.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CashPositionReservationWorkflows {
    private CashPositionReservationWorkflows() {}

    public static CashPositionReservationManager newCashPositionReservationManager(CashPositionReservationStore store, Clock clock) {
        return new CashPositionReservationManager(
                store,
                CashPositionReservationRules.defaultCashPositionReservationValidator(),
                clock,
                new ArrayList<>());
    }
}
