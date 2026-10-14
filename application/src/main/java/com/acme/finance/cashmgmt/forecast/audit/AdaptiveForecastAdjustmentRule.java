package com.acme.finance.cashmgmt.forecast.audit;

import java.util.List;

/** A rule a adaptive forecast adjustment must pass. Check returns its problems, or none. */
public interface AdaptiveForecastAdjustmentRule {
    List<String> check(AdaptiveForecastAdjustment item);
}
