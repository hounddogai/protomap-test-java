package com.acme.finance.revrec.billing.budget;

import java.util.List;

/** A rule a regional billing estimate must pass. Check returns its problems, or none. */
public interface RegionalBillingEstimateRule {
    List<String> check(RegionalBillingEstimate item);
}
