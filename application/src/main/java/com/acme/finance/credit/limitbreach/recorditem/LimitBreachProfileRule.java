package com.acme.finance.credit.limitbreach.recorditem;

import java.util.List;

/** A rule a limit breach profile must pass. Check returns its problems, or none. */
public interface LimitBreachProfileRule {
    List<String> check(LimitBreachProfile item);
}
