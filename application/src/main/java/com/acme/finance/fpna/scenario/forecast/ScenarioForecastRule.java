package com.acme.finance.fpna.scenario.forecast;

import java.util.List;

/** A rule a scenario forecast must pass. Check returns its problems, or none. */
public interface ScenarioForecastRule {
    List<String> check(ScenarioForecast item);
}
