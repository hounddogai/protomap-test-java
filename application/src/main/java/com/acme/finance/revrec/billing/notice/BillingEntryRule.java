package com.acme.finance.revrec.billing.notice;

import java.util.List;

/** A rule a billing entry must pass. Check returns its problems, or none. */
public interface BillingEntryRule {
    List<String> check(BillingEntry item);
}
