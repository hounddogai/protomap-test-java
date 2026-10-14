package com.acme.finance.credit.limitbreach.breachagreement;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualLimitBreachAgreementWorkflows {
    private ManualLimitBreachAgreementWorkflows() {}

    public static ManualLimitBreachAgreementService newManualLimitBreachAgreementService(ManualLimitBreachAgreementStore store, Clock clock) {
        return new ManualLimitBreachAgreementService(
                store,
                ManualLimitBreachAgreementRules.defaultManualLimitBreachAgreementValidator(),
                clock,
                new ArrayList<>());
    }
}
