package com.acme.finance.revrec.billing.budget;

import java.util.List;

/** A rule a scheduled billing threshold must pass. Check returns its problems, or none. */
public interface ScheduledBillingThresholdRule {
    List<String> check(ScheduledBillingThreshold item);
}
