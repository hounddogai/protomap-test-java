package com.acme.finance.cashmgmt.forecast.agreement;

import java.util.List;

/** A rule a adaptive forecast batch must pass. Check returns its problems, or none. */
public interface AdaptiveForecastBatchRule {
    List<String> check(AdaptiveForecastBatch item);
}
