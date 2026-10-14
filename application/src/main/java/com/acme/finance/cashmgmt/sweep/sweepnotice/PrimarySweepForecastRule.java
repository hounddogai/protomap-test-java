package com.acme.finance.cashmgmt.sweep.sweepnotice;

import java.util.List;

/** A rule a primary sweep forecast must pass. Check returns its problems, or none. */
public interface PrimarySweepForecastRule {
    List<String> check(PrimarySweepForecast item);
}
