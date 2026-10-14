package com.acme.finance.cashmgmt.bankstatement.rollup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BankStatementReservationWorkflows {
    private BankStatementReservationWorkflows() {}

    public static BankStatementReservationDesk newBankStatementReservationDesk(BankStatementReservationStore store, Clock clock, Registry flags) {
        return new BankStatementReservationDesk(
                store,
                BankStatementReservationRules.defaultBankStatementReservationValidator(),
                clock,
                new ArrayList<>(),
                BankStatementReservationEngines.defaultBankStatementReservationEngine(flags));
    }
}
