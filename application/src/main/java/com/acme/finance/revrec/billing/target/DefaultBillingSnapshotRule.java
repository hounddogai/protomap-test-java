package com.acme.finance.revrec.billing.target;

import java.util.List;

/** A rule a default billing snapshot must pass. Check returns its problems, or none. */
public interface DefaultBillingSnapshotRule {
    List<String> check(DefaultBillingSnapshot item);
}
