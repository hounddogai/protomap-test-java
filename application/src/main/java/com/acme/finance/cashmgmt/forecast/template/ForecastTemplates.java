package com.acme.finance.cashmgmt.forecast.template;

public final class ForecastTemplates {
    private ForecastTemplates() {}

    /** Starts a forecast template in status created. */
    public static ForecastTemplate newForecastTemplate(String code, String name) {
        return new ForecastTemplate(code, name, false, 0, 0.0, "", 0.0, "", ForecastTemplateStatus.CREATED);
    }
}
