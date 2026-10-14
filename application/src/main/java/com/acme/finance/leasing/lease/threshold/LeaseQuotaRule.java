package com.acme.finance.leasing.lease.threshold;

import java.util.List;

/** A rule a lease quota must pass. Check returns its problems, or none. */
public interface LeaseQuotaRule {
    List<String> check(LeaseQuota item);
}
