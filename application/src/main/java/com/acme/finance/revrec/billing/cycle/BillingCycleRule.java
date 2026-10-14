package com.acme.finance.revrec.billing.cycle;

import java.util.List;

/** A rule a billing cycle must pass. Check returns its problems, or none. */
public interface BillingCycleRule {
    List<String> check(BillingCycle item);
}
