package com.acme.finance.regreport.template.assignment;

public final class TemplateForecasts {
    private TemplateForecasts() {}

    /** Starts a template forecast in status draft. */
    public static TemplateForecast newTemplateForecast(String code, String name) {
        return new TemplateForecast(code, name, 0.0, "", 0, 0.0, false, "", 0, 0, TemplateForecastStatus.DRAFT);
    }
}
