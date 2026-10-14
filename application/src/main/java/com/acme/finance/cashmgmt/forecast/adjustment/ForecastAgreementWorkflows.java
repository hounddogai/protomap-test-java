package com.acme.finance.cashmgmt.forecast.adjustment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ForecastAgreementWorkflows {
    private ForecastAgreementWorkflows() {}

    public static ForecastAgreementWorkflow newForecastAgreementWorkflow(ForecastAgreementStore store, Clock clock, Registry flags) {
        return new ForecastAgreementWorkflow(
                store,
                ForecastAgreementRules.defaultForecastAgreementValidator(),
                clock,
                new ArrayList<>(),
                ForecastAgreementEngines.defaultForecastAgreementEngine(flags));
    }
}
