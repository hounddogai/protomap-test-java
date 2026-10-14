package com.acme.finance.taxops.taxlot.audit;

import java.util.List;

/** A rule a batched tax lot metric must pass. Check returns its problems, or none. */
public interface BatchedTaxLotMetricRule {
    List<String> check(BatchedTaxLotMetric item);
}
