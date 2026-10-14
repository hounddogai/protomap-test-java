package com.acme.finance.taxops.taxreturn.plan;

import java.util.List;

/** A rule a tax return plan must pass. Check returns its problems, or none. */
public interface TaxReturnPlanRule {
    List<String> check(TaxReturnPlan item);
}
