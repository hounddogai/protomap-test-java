package com.acme.finance.revrec.deferral.rollup;

import java.util.List;

/** A rule a deferral metric must pass. Check returns its problems, or none. */
public interface DeferralMetricRule {
    List<String> check(DeferralMetric item);
}
