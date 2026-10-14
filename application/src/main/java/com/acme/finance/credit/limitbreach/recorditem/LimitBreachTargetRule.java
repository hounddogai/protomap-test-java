package com.acme.finance.credit.limitbreach.recorditem;

import java.util.List;

/** A rule a limit breach target must pass. Check returns its problems, or none. */
public interface LimitBreachTargetRule {
    List<String> check(LimitBreachTarget item);
}
