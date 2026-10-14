package com.acme.finance.taxops.withholding.baseline;

import java.util.List;

/** A rule a withholding metric must pass. Check returns its problems, or none. */
public interface WithholdingMetricRule {
    List<String> check(WithholdingMetric item);
}
