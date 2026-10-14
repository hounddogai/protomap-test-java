package com.acme.finance.leasing.remeasurement.score;

import java.util.List;

/** A rule a lenient remeasurement forecast must pass. Check returns its problems, or none. */
public interface LenientRemeasurementForecastRule {
    List<String> check(LenientRemeasurementForecast item);
}
