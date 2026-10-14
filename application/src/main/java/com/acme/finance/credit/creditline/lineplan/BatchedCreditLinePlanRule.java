package com.acme.finance.credit.creditline.lineplan;

import java.util.List;

/** A rule a batched credit line plan must pass. Check returns its problems, or none. */
public interface BatchedCreditLinePlanRule {
    List<String> check(BatchedCreditLinePlan item);
}
