package com.acme.finance.closeops.accrual.ledger;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CappedAccrualRuleWorkflows {
    private CappedAccrualRuleWorkflows() {}

    public static CappedAccrualRuleWorkflow newCappedAccrualRuleWorkflow(CappedAccrualRuleStore store, Clock clock) {
        return new CappedAccrualRuleWorkflow(
                store,
                CappedAccrualRuleRules.defaultCappedAccrualRuleValidator(),
                clock,
                new ArrayList<>());
    }
}
