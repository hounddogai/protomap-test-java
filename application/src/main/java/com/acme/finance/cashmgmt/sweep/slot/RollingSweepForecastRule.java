package com.acme.finance.cashmgmt.sweep.slot;

import java.util.List;

/** A rule a rolling sweep forecast must pass. Check returns its problems, or none. */
public interface RollingSweepForecastRule {
    List<String> check(RollingSweepForecast item);
}
