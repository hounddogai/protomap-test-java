package com.acme.finance.credit.covenant.milestone;

import java.util.List;

/** A rule a covenant milestone must pass. Check returns its problems, or none. */
public interface CovenantMilestoneRule {
    List<String> check(CovenantMilestone item);
}
