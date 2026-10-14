package com.acme.finance.credit.limitbreach.baseline;

import java.util.List;

/** A rule a limit breach baseline must pass. Check returns its problems, or none. */
public interface LimitBreachBaselineRule {
    List<String> check(LimitBreachBaseline item);
}
