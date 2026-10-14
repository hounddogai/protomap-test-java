package com.acme.finance.credit.covenant.tier;

import java.util.List;

/** A rule a tiered covenant milestone must pass. Check returns its problems, or none. */
public interface TieredCovenantMilestoneRule {
    List<String> check(TieredCovenantMilestone item);
}
