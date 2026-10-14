package com.acme.finance.cashmgmt.forecast.forecastaudit;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AdaptiveForecastRuleWorkflows {
    private AdaptiveForecastRuleWorkflows() {}

    public static AdaptiveForecastRuleManager newAdaptiveForecastRuleManager(AdaptiveForecastRuleStore store, Clock clock, Registry flags) {
        return new AdaptiveForecastRuleManager(
                store,
                AdaptiveForecastRuleRules.defaultAdaptiveForecastRuleValidator(),
                clock,
                new ArrayList<>(),
                AdaptiveForecastRuleEngines.defaultAdaptiveForecastRuleEngine(flags));
    }
}
