package com.acme.finance.investor.fund.fundmetric;

import java.util.List;

/** A rule a legacy fund metric must pass. Check returns its problems, or none. */
public interface LegacyFundMetricRule {
    List<String> check(LegacyFundMetric item);
}
