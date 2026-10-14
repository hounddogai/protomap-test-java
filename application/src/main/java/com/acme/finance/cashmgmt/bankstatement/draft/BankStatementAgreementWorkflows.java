package com.acme.finance.cashmgmt.bankstatement.draft;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BankStatementAgreementWorkflows {
    private BankStatementAgreementWorkflows() {}

    public static BankStatementAgreementCoordinator newBankStatementAgreementCoordinator(BankStatementAgreementStore store, Clock clock, Registry flags) {
        return new BankStatementAgreementCoordinator(
                store,
                BankStatementAgreementRules.defaultBankStatementAgreementValidator(),
                clock,
                new ArrayList<>(),
                BankStatementAgreementEngines.defaultBankStatementAgreementEngine(flags));
    }
}
