package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LegacyBankStatementRuleWorkflows {
    private LegacyBankStatementRuleWorkflows() {}

    public static LegacyBankStatementRuleService newLegacyBankStatementRuleService(LegacyBankStatementRuleStore store, Clock clock, Registry flags) {
        return new LegacyBankStatementRuleService(
                store,
                LegacyBankStatementRuleRules.defaultLegacyBankStatementRuleValidator(),
                clock,
                new ArrayList<>(),
                LegacyBankStatementRuleEngines.defaultLegacyBankStatementRuleEngine(flags));
    }
}
