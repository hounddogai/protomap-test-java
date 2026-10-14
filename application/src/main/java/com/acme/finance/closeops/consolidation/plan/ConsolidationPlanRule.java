package com.acme.finance.closeops.consolidation.plan;

import java.util.List;

/** A rule a consolidation plan must pass. Check returns its problems, or none. */
public interface ConsolidationPlanRule {
    List<String> check(ConsolidationPlan item);
}
