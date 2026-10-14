package com.acme.finance.cashmgmt.cashposition.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CashPositionRuleWorkflows {
    private CashPositionRuleWorkflows() {}

    public static CashPositionRuleDesk newCashPositionRuleDesk(CashPositionRuleStore store, Clock clock) {
        return new CashPositionRuleDesk(
                store,
                CashPositionRuleRules.defaultCashPositionRuleValidator(),
                clock,
                new ArrayList<>(),
                CashPositionRuleEngines.defaultCashPositionRuleEngine());
    }
}
