package com.acme.finance.taxops.withholding.milestone;

import java.util.List;

/** A rule a primary withholding milestone must pass. Check returns its problems, or none. */
public interface PrimaryWithholdingMilestoneRule {
    List<String> check(PrimaryWithholdingMilestone item);
}
