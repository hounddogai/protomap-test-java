package com.acme.finance.leasing.lease.recorditem;

import java.util.List;

/** A rule a manual lease quota must pass. Check returns its problems, or none. */
public interface ManualLeaseQuotaRule {
    List<String> check(ManualLeaseQuota item);
}
