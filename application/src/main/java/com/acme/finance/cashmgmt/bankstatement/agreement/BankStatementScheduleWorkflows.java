package com.acme.finance.cashmgmt.bankstatement.agreement;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BankStatementScheduleWorkflows {
    private BankStatementScheduleWorkflows() {}

    public static BankStatementScheduleCoordinator newBankStatementScheduleCoordinator(BankStatementScheduleStore store, Clock clock, Registry flags) {
        return new BankStatementScheduleCoordinator(
                store,
                BankStatementScheduleRules.defaultBankStatementScheduleValidator(),
                clock,
                new ArrayList<>(),
                BankStatementScheduleEngines.defaultBankStatementScheduleEngine(flags));
    }
}
