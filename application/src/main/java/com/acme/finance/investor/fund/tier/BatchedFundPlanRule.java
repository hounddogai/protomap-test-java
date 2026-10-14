package com.acme.finance.investor.fund.tier;

import java.util.List;

/** A rule a batched fund plan must pass. Check returns its problems, or none. */
public interface BatchedFundPlanRule {
    List<String> check(BatchedFundPlan item);
}
