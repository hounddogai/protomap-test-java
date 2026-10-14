package com.acme.finance.credit.creditline.notice;

import java.util.List;

/** A rule a pending credit line milestone must pass. Check returns its problems, or none. */
public interface PendingCreditLineMilestoneRule {
    List<String> check(PendingCreditLineMilestone item);
}
