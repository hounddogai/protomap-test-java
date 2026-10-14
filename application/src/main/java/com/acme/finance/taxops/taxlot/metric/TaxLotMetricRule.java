package com.acme.finance.taxops.taxlot.metric;

import java.util.List;

/** A rule a tax lot metric must pass. Check returns its problems, or none. */
public interface TaxLotMetricRule {
    List<String> check(TaxLotMetric item);
}
