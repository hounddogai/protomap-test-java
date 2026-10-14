package com.acme.finance.revrec.billing.group;

import java.util.List;

/** A rule a billing group must pass. Check returns its problems, or none. */
public interface BillingGroupRule {
    List<String> check(BillingGroup item);
}
