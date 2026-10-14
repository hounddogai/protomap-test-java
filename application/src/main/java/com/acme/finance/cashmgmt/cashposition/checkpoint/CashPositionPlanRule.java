package com.acme.finance.cashmgmt.cashposition.checkpoint;

import java.util.List;

/** A rule a cash position plan must pass. Check returns its problems, or none. */
public interface CashPositionPlanRule {
    List<String> check(CashPositionPlan item);
}
