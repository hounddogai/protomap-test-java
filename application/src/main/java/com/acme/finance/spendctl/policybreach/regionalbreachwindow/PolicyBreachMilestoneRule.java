package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import java.util.List;

/** A rule a policy breach milestone must pass. Check returns its problems, or none. */
public interface PolicyBreachMilestoneRule {
    List<String> check(PolicyBreachMilestone item);
}
