package com.acme.finance.fpna.scenario.forecast;

public final class ScenarioForecasts {
    private ScenarioForecasts() {}

    /** Starts a scenario forecast in status new. */
    public static ScenarioForecast newScenarioForecast(String code, String label) {
        return new ScenarioForecast(code, label, 0, 0, "", 0, false, "", "", "", ScenarioForecastStatus.NEW);
    }
}
