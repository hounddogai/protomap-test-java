package com.acme.finance.credit.creditline.milestone;

import java.util.List;

/** A rule a credit line milestone must pass. Check returns its problems, or none. */
public interface CreditLineMilestoneRule {
    List<String> check(CreditLineMilestone item);
}
