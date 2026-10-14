package com.acme.finance.cashmgmt.forecast.adjustment;

import java.util.List;

/** A rule a forecast adjustment must pass. Check returns its problems, or none. */
public interface ForecastAdjustmentRule {
    List<String> check(ForecastAdjustment item);
}
