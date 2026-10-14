package com.acme.finance.revrec.billing.allocation;

import java.util.List;

/** A rule a billing allocation must pass. Check returns its problems, or none. */
public interface BillingAllocationRule {
    List<String> check(BillingAllocation item);
}
