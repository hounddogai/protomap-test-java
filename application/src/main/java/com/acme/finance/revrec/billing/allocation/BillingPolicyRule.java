package com.acme.finance.revrec.billing.allocation;

import java.util.List;

/** A rule a billing policy must pass. Check returns its problems, or none. */
public interface BillingPolicyRule {
    List<String> check(BillingPolicy item);
}
