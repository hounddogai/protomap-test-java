package com.acme.finance.leasing.lease.checkpoint;

import java.util.List;

/** A rule a pending lease policy must pass. Check returns its problems, or none. */
public interface PendingLeasePolicyRule {
    List<String> check(PendingLeasePolicy item);
}
