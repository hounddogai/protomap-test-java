package com.acme.finance.closeops.accrual.milestone;

import java.util.List;

/** A rule a adaptive accrual milestone must pass. Check returns its problems, or none. */
public interface AdaptiveAccrualMilestoneRule {
    List<String> check(AdaptiveAccrualMilestone item);
}
