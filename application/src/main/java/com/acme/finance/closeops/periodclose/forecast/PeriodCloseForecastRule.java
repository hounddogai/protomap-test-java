package com.acme.finance.closeops.periodclose.forecast;

import java.util.List;

/** A rule a period close forecast must pass. Check returns its problems, or none. */
public interface PeriodCloseForecastRule {
    List<String> check(PeriodCloseForecast item);
}
