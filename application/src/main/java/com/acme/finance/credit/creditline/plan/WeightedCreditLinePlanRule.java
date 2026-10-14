package com.acme.finance.credit.creditline.plan;

import java.util.List;

/** A rule a weighted credit line plan must pass. Check returns its problems, or none. */
public interface WeightedCreditLinePlanRule {
    List<String> check(WeightedCreditLinePlan item);
}
