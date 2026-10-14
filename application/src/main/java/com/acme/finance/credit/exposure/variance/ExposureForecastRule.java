package com.acme.finance.credit.exposure.variance;

import java.util.List;

/** A rule a exposure forecast must pass. Check returns its problems, or none. */
public interface ExposureForecastRule {
    List<String> check(ExposureForecast item);
}
