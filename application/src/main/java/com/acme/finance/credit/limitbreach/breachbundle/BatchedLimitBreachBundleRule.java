package com.acme.finance.credit.limitbreach.breachbundle;

import java.util.List;

/** A rule a batched limit breach bundle must pass. Check returns its problems, or none. */
public interface BatchedLimitBreachBundleRule {
    List<String> check(BatchedLimitBreachBundle item);
}
