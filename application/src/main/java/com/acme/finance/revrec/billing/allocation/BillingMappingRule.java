package com.acme.finance.revrec.billing.allocation;

import java.util.List;

/** A rule a billing mapping must pass. Check returns its problems, or none. */
public interface BillingMappingRule {
    List<String> check(BillingMapping item);
}
