package com.acme.finance.revrec.schedule.segment;

import java.util.List;

/** A rule a schedule forecast must pass. Check returns its problems, or none. */
public interface ScheduleForecastRule {
    List<String> check(ScheduleForecast item);
}
