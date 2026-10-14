package com.acme.finance.revrec.billing.billingdigest;

import java.util.List;

/** A rule a manual billing policy must pass. Check returns its problems, or none. */
public interface ManualBillingPolicyRule {
    List<String> check(ManualBillingPolicy item);
}
