package com.acme.finance.credit.creditline.milestone;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CreditLineRuleWorkflows {
    private CreditLineRuleWorkflows() {}

    public static CreditLineRuleService newCreditLineRuleService(CreditLineRuleStore store, Clock clock, Registry flags) {
        return new CreditLineRuleService(
                store,
                CreditLineRuleRules.defaultCreditLineRuleValidator(),
                clock,
                new ArrayList<>(),
                CreditLineRuleEngines.defaultCreditLineRuleEngine(flags));
    }
}
