package com.acme.finance.credit.limitbreach.milestone;

import java.util.List;

/** A rule a rolling limit breach milestone must pass. Check returns its problems, or none. */
public interface RollingLimitBreachMilestoneRule {
    List<String> check(RollingLimitBreachMilestone item);
}
