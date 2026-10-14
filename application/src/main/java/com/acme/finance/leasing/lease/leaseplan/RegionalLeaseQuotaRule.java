package com.acme.finance.leasing.lease.leaseplan;

import java.util.List;

/** A rule a regional lease quota must pass. Check returns its problems, or none. */
public interface RegionalLeaseQuotaRule {
    List<String> check(RegionalLeaseQuota item);
}
