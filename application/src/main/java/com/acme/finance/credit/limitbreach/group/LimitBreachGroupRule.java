package com.acme.finance.credit.limitbreach.group;

import java.util.List;

/** A rule a limit breach group must pass. Check returns its problems, or none. */
public interface LimitBreachGroupRule {
    List<String> check(LimitBreachGroup item);
}
