package com.acme.finance.taxops.taxreturn.adjustment;

import java.util.List;

/** A rule a tax return metric must pass. Check returns its problems, or none. */
public interface TaxReturnMetricRule {
    List<String> check(TaxReturnMetric item);
}
