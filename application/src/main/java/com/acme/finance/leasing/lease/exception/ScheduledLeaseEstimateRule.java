package com.acme.finance.leasing.lease.exception;

import java.util.List;

/** A rule a scheduled lease estimate must pass. Check returns its problems, or none. */
public interface ScheduledLeaseEstimateRule {
    List<String> check(ScheduledLeaseEstimate item);
}
