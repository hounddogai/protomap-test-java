package com.acme.finance.investor.fund.fundreservation;

import java.util.List;

/** A rule a regional fund metric must pass. Check returns its problems, or none. */
public interface RegionalFundMetricRule {
    List<String> check(RegionalFundMetric item);
}
