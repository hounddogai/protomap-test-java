package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import java.util.List;

/** A rule a seasonal performance obligation bundle must pass. Check returns its problems, or none. */
public interface SeasonalPerformanceObligationBundleRule {
    List<String> check(SeasonalPerformanceObligationBundle item);
}
