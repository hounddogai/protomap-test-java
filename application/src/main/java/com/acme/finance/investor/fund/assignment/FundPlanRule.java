package com.acme.finance.investor.fund.assignment;

import java.util.List;

/** A rule a fund plan must pass. Check returns its problems, or none. */
public interface FundPlanRule {
    List<String> check(FundPlan item);
}
