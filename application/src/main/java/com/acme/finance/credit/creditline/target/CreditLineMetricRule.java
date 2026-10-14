package com.acme.finance.credit.creditline.target;

import java.util.List;

/** A rule a credit line metric must pass. Check returns its problems, or none. */
public interface CreditLineMetricRule {
    List<String> check(CreditLineMetric item);
}
