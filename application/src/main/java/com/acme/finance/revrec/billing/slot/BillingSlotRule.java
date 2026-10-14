package com.acme.finance.revrec.billing.slot;

import java.util.List;

/** A rule a billing slot must pass. Check returns its problems, or none. */
public interface BillingSlotRule {
    List<String> check(BillingSlot item);
}
