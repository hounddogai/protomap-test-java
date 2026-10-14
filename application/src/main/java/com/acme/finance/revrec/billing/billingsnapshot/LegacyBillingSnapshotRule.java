package com.acme.finance.revrec.billing.billingsnapshot;

import java.util.List;

/** A rule a legacy billing snapshot must pass. Check returns its problems, or none. */
public interface LegacyBillingSnapshotRule {
    List<String> check(LegacyBillingSnapshot item);
}
