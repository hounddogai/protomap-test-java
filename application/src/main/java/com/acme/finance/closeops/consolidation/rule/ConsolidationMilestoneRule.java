package com.acme.finance.closeops.consolidation.rule;

import java.util.List;

/** A rule a consolidation milestone must pass. Check returns its problems, or none. */
public interface ConsolidationMilestoneRule {
    List<String> check(ConsolidationMilestone item);
}
