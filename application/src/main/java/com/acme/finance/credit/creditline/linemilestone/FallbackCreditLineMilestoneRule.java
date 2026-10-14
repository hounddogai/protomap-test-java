package com.acme.finance.credit.creditline.linemilestone;

import java.util.List;

/** A rule a fallback credit line milestone must pass. Check returns its problems, or none. */
public interface FallbackCreditLineMilestoneRule {
    List<String> check(FallbackCreditLineMilestone item);
}
