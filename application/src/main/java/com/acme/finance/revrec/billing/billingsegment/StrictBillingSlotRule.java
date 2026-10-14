package com.acme.finance.revrec.billing.billingsegment;

import java.util.List;

/** A rule a strict billing slot must pass. Check returns its problems, or none. */
public interface StrictBillingSlotRule {
    List<String> check(StrictBillingSlot item);
}
