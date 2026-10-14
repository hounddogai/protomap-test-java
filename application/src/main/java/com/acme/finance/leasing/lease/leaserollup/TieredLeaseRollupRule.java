package com.acme.finance.leasing.lease.leaserollup;

import java.util.List;

/** A rule a tiered lease rollup must pass. Check returns its problems, or none. */
public interface TieredLeaseRollupRule {
    List<String> check(TieredLeaseRollup item);
}
