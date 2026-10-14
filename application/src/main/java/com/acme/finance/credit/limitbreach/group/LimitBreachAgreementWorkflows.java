package com.acme.finance.credit.limitbreach.group;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LimitBreachAgreementWorkflows {
    private LimitBreachAgreementWorkflows() {}

    public static LimitBreachAgreementManager newLimitBreachAgreementManager(LimitBreachAgreementStore store, Clock clock) {
        return new LimitBreachAgreementManager(
                store,
                LimitBreachAgreementRules.defaultLimitBreachAgreementValidator(),
                clock,
                new ArrayList<>());
    }
}
