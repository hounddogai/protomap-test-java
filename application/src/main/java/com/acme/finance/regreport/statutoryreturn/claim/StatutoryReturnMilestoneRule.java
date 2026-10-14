package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.List;

/** A rule a statutory return milestone must pass. Check returns its problems, or none. */
public interface StatutoryReturnMilestoneRule {
    List<String> check(StatutoryReturnMilestone item);
}
