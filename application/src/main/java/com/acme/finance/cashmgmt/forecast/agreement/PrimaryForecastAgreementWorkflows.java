package com.acme.finance.cashmgmt.forecast.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PrimaryForecastAgreementWorkflows {
    private PrimaryForecastAgreementWorkflows() {}

    public static PrimaryForecastAgreementWorkflow newPrimaryForecastAgreementWorkflow(PrimaryForecastAgreementStore store, Clock clock) {
        return new PrimaryForecastAgreementWorkflow(
                store,
                PrimaryForecastAgreementRules.defaultPrimaryForecastAgreementValidator(),
                clock,
                new ArrayList<>(),
                PrimaryForecastAgreementEngines.defaultPrimaryForecastAgreementEngine());
    }
}
