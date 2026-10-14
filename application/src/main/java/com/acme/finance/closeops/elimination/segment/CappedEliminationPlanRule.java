package com.acme.finance.closeops.elimination.segment;

import java.util.List;

/** A rule a capped elimination plan must pass. Check returns its problems, or none. */
public interface CappedEliminationPlanRule {
    List<String> check(CappedEliminationPlan item);
}
