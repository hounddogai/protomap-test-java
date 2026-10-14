package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StrictLimitBreachAgreementWorkflows {
    private StrictLimitBreachAgreementWorkflows() {}

    public static StrictLimitBreachAgreementService newStrictLimitBreachAgreementService(StrictLimitBreachAgreementStore store, Clock clock) {
        return new StrictLimitBreachAgreementService(
                store,
                StrictLimitBreachAgreementRules.defaultStrictLimitBreachAgreementValidator(),
                clock,
                new ArrayList<>());
    }
}
