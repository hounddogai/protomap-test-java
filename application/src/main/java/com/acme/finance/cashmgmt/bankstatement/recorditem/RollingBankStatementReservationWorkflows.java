package com.acme.finance.cashmgmt.bankstatement.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RollingBankStatementReservationWorkflows {
    private RollingBankStatementReservationWorkflows() {}

    public static RollingBankStatementReservationDesk newRollingBankStatementReservationDesk(RollingBankStatementReservationStore store, Clock clock) {
        return new RollingBankStatementReservationDesk(
                store,
                RollingBankStatementReservationRules.defaultRollingBankStatementReservationValidator(),
                clock,
                new ArrayList<>());
    }
}
