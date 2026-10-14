package com.acme.finance.leasing.lease.manifest;

import java.util.List;

/** A rule a tiered lease estimate must pass. Check returns its problems, or none. */
public interface TieredLeaseEstimateRule {
    List<String> check(TieredLeaseEstimate item);
}
