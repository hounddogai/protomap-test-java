package com.acme.finance.regreport.validation.manifest;

import java.util.List;

/** A rule a validation forecast must pass. Check returns its problems, or none. */
public interface ValidationForecastRule {
    List<String> check(ValidationForecast item);
}
