package com.acme.finance.cashmgmt.pool.notice;

import java.util.List;

/** A rule a seasonal pool metric must pass. Check returns its problems, or none. */
public interface SeasonalPoolMetricRule {
    List<String> check(SeasonalPoolMetric item);
}
