package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.List;

/** A rule a remeasurement forecast must pass. Check returns its problems, or none. */
public interface RemeasurementForecastRule {
    List<String> check(RemeasurementForecast item);
}
