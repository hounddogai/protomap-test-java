package com.acme.finance.taxops.filing.audit;

import java.util.List;

/** A rule a filing plan must pass. Check returns its problems, or none. */
public interface FilingPlanRule {
    List<String> check(FilingPlan item);
}
