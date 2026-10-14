package com.acme.finance.regreport.validation.manifest;

public final class ValidationForecasts {
    private ValidationForecasts() {}

    /** Starts a validation forecast in status draft. */
    public static ValidationForecast newValidationForecast(String code, String name) {
        return new ValidationForecast(code, name, 0.0, 0.0, "", 0.0, ValidationForecastStatus.DRAFT);
    }
}
