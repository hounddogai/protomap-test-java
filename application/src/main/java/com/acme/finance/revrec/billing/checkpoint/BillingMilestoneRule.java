package com.acme.finance.revrec.billing.checkpoint;

import java.util.List;

/** A rule a billing milestone must pass. Check returns its problems, or none. */
public interface BillingMilestoneRule {
    List<String> check(BillingMilestone item);
}
