package com.acme.finance.fpna.scenario.forecast;

import java.util.ArrayList;
import java.util.List;

public final class ScenarioForecastRules {
    private ScenarioForecastRules() {}

    public static ScenarioForecastValidator defaultScenarioForecastValidator() {
        return new ScenarioForecastValidator(
                new ArrayList<>(List.of(
                        new ScenarioForecastCodeLengthRule(16),
                        new ScenarioForecastRequiredCurrencyRule("scenario forecast needs a value"),
                        new ScenarioForecastCurrencyLengthRule(80),
                        new ScenarioForecastRequiredLabelRule("scenario forecast needs an entry"),
                        new ScenarioForecastGraceDaysRangeRule(64, 120))));
    }
}
