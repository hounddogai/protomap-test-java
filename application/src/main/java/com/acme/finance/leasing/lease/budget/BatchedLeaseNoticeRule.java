package com.acme.finance.leasing.lease.budget;

import java.util.List;

/** A rule a batched lease notice must pass. Check returns its problems, or none. */
public interface BatchedLeaseNoticeRule {
    List<String> check(BatchedLeaseNotice item);
}
