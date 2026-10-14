package com.acme.finance.cashmgmt.bankstatement.variance;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BankStatementRuleWorkflows {
    private BankStatementRuleWorkflows() {}

    public static BankStatementRuleDesk newBankStatementRuleDesk(BankStatementRuleStore store, Clock clock, Registry flags) {
        return new BankStatementRuleDesk(
                store,
                BankStatementRuleRules.defaultBankStatementRuleValidator(),
                clock,
                new ArrayList<>(),
                BankStatementRuleEngines.defaultBankStatementRuleEngine(flags));
    }
}
