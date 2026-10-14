package com.acme.finance.regreport.statutoryreturn.estimate;

import java.util.List;

/** A rule a global statutory return metric must pass. Check returns its problems, or none. */
public interface GlobalStatutoryReturnMetricRule {
    List<String> check(GlobalStatutoryReturnMetric item);
}
