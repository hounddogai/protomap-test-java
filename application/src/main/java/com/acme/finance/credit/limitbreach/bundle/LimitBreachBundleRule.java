package com.acme.finance.credit.limitbreach.bundle;

import java.util.List;

/** A rule a limit breach bundle must pass. Check returns its problems, or none. */
public interface LimitBreachBundleRule {
    List<String> check(LimitBreachBundle item);
}
