package com.acme.finance.revrec.billing.cycle;

import java.util.List;

/** A rule a billing assignment must pass. Check returns its problems, or none. */
public interface BillingAssignmentRule {
    List<String> check(BillingAssignment item);
}
