package com.acme.finance.revrec.billing.quota;

import java.util.List;

/** A rule a billing threshold must pass. Check returns its problems, or none. */
public interface BillingThresholdRule {
    List<String> check(BillingThreshold item);
}
