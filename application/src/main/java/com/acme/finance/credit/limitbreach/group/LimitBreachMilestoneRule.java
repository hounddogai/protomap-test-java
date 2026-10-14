package com.acme.finance.credit.limitbreach.group;

import java.util.List;

/** A rule a limit breach milestone must pass. Check returns its problems, or none. */
public interface LimitBreachMilestoneRule {
    List<String> check(LimitBreachMilestone item);
}
