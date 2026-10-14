package com.acme.finance.fpna.driver.forecast;

import java.util.List;

/** A rule a driver forecast must pass. Check returns its problems, or none. */
public interface DriverForecastRule {
    List<String> check(DriverForecast item);
}
