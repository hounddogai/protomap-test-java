package com.acme.finance.revrec.schedule.globalschedulebatch;

import java.util.List;

/** A rule a adaptive schedule forecast must pass. Check returns its problems, or none. */
public interface AdaptiveScheduleForecastRule {
    List<String> check(AdaptiveScheduleForecast item);
}
