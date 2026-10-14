package com.acme.finance.credit.limitbreach.bundle;

import java.util.List;

/** A rule a limit breach policy must pass. Check returns its problems, or none. */
public interface LimitBreachPolicyRule {
    List<String> check(LimitBreachPolicy item);
}
