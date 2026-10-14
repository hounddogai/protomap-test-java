package com.acme.finance.credit.limitbreach.estimate;

import java.util.List;

/** A rule a strict limit breach estimate must pass. Check returns its problems, or none. */
public interface StrictLimitBreachEstimateRule {
    List<String> check(StrictLimitBreachEstimate item);
}
