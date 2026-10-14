package com.acme.finance.credit.creditline.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CreditLineTargetWorkflows {
    private CreditLineTargetWorkflows() {}

    public static CreditLineTargetWorkflow newCreditLineTargetWorkflow(CreditLineTargetStore store, Clock clock) {
        return new CreditLineTargetWorkflow(
                store,
                CreditLineTargetRules.defaultCreditLineTargetValidator(),
                clock,
                new ArrayList<>(),
                CreditLineTargetEngines.defaultCreditLineTargetEngine());
    }
}
