package com.acme.finance.credit.limitbreach.batch;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RegionalLimitBreachAgreementWorkflows {
    private RegionalLimitBreachAgreementWorkflows() {}

    public static RegionalLimitBreachAgreementWorkflow newRegionalLimitBreachAgreementWorkflow(RegionalLimitBreachAgreementStore store, Clock clock) {
        return new RegionalLimitBreachAgreementWorkflow(
                store,
                RegionalLimitBreachAgreementRules.defaultRegionalLimitBreachAgreementValidator(),
                clock,
                new ArrayList<>());
    }
}
