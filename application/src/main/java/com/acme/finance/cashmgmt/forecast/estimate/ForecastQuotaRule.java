package com.acme.finance.cashmgmt.forecast.estimate;

import java.util.List;

/** A rule a forecast quota must pass. Check returns its problems, or none. */
public interface ForecastQuotaRule {
    List<String> check(ForecastQuota item);
}
