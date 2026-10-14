package com.acme.finance.credit.exposure.forecast;

import java.util.List;

/** A rule a capped exposure forecast must pass. Check returns its problems, or none. */
public interface CappedExposureForecastRule {
    List<String> check(CappedExposureForecast item);
}
