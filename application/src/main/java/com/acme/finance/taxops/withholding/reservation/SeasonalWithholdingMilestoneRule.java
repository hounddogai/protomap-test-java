package com.acme.finance.taxops.withholding.reservation;

import java.util.List;

/** A rule a seasonal withholding milestone must pass. Check returns its problems, or none. */
public interface SeasonalWithholdingMilestoneRule {
    List<String> check(SeasonalWithholdingMilestone item);
}
