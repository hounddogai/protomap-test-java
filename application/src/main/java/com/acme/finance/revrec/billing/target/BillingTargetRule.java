package com.acme.finance.revrec.billing.target;

import java.util.List;

/** A rule a billing target must pass. Check returns its problems, or none. */
public interface BillingTargetRule {
    List<String> check(BillingTarget item);
}
