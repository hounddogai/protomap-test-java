package com.acme.finance.cashmgmt.bankstatement.entry;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BankStatementTemplateWorkflows {
    private BankStatementTemplateWorkflows() {}

    public static BankStatementTemplateService newBankStatementTemplateService(BankStatementTemplateStore store, Clock clock, Registry flags) {
        return new BankStatementTemplateService(
                store,
                BankStatementTemplateRules.defaultBankStatementTemplateValidator(),
                clock,
                new ArrayList<>(),
                BankStatementTemplateEngines.defaultBankStatementTemplateEngine(flags));
    }
}
