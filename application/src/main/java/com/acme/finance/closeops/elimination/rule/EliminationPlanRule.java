package com.acme.finance.closeops.elimination.rule;

import java.util.List;

/** A rule a elimination plan must pass. Check returns its problems, or none. */
public interface EliminationPlanRule {
    List<String> check(EliminationPlan item);
}
