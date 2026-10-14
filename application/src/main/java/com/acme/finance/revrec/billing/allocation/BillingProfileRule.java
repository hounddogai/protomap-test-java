package com.acme.finance.revrec.billing.allocation;

import java.util.List;

/** A rule a billing profile must pass. Check returns its problems, or none. */
public interface BillingProfileRule {
    List<String> check(BillingProfile item);
}
