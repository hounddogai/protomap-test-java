package com.acme.finance.leasing.lease.manifest;

import java.util.List;

/** A rule a batched lease policy must pass. Check returns its problems, or none. */
public interface BatchedLeasePolicyRule {
    List<String> check(BatchedLeasePolicy item);
}
