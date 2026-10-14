package com.acme.finance.credit.creditline.linegroup;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CreditLineBudgetWorkflows {
    private CreditLineBudgetWorkflows() {}

    public static CreditLineBudgetWorkflow newCreditLineBudgetWorkflow(CreditLineBudgetStore store, Clock clock) {
        return new CreditLineBudgetWorkflow(
                store,
                CreditLineBudgetRules.defaultCreditLineBudgetValidator(),
                clock,
                new ArrayList<>(),
                CreditLineBudgetEngines.defaultCreditLineBudgetEngine());
    }
}
