package com.acme.finance.revrec.billing.snapshot;

import java.util.List;

/** A rule a capped billing snapshot must pass. Check returns its problems, or none. */
public interface CappedBillingSnapshotRule {
    List<String> check(CappedBillingSnapshot item);
}
