package com.acme.finance.leasing.lease.bundle;

import java.util.List;

/** A rule a pending lease override must pass. Check returns its problems, or none. */
public interface PendingLeaseOverrideRule {
    List<String> check(PendingLeaseOverride item);
}
