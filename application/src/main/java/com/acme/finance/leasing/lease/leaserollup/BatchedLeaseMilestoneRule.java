package com.acme.finance.leasing.lease.leaserollup;

import java.util.List;

/** A rule a batched lease milestone must pass. Check returns its problems, or none. */
public interface BatchedLeaseMilestoneRule {
    List<String> check(BatchedLeaseMilestone item);
}
