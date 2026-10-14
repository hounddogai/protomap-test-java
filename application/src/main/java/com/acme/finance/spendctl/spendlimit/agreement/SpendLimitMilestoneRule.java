package com.acme.finance.spendctl.spendlimit.agreement;

import java.util.List;

/** A rule a spend limit milestone must pass. Check returns its problems, or none. */
public interface SpendLimitMilestoneRule {
    List<String> check(SpendLimitMilestone item);
}
