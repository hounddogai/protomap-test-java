package com.acme.finance.credit.creditline.plan;

import java.util.List;

/** A rule a credit line plan must pass. Check returns its problems, or none. */
public interface CreditLinePlanRule {
    List<String> check(CreditLinePlan item);
}
