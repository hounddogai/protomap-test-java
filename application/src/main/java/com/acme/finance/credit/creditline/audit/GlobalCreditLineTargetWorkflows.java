package com.acme.finance.credit.creditline.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalCreditLineTargetWorkflows {
    private GlobalCreditLineTargetWorkflows() {}

    public static GlobalCreditLineTargetService newGlobalCreditLineTargetService(GlobalCreditLineTargetStore store, Clock clock) {
        return new GlobalCreditLineTargetService(
                store,
                GlobalCreditLineTargetRules.defaultGlobalCreditLineTargetValidator(),
                clock,
                new ArrayList<>());
    }
}
