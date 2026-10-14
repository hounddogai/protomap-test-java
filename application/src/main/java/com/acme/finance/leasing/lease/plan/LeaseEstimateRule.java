package com.acme.finance.leasing.lease.plan;

import java.util.List;

/** A rule a lease estimate must pass. Check returns its problems, or none. */
public interface LeaseEstimateRule {
    List<String> check(LeaseEstimate item);
}
