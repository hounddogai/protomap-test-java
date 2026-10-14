package com.acme.finance.leasing.lease.rollup;

import java.util.List;

/** A rule a lease rollup must pass. Check returns its problems, or none. */
public interface LeaseRollupRule {
    List<String> check(LeaseRollup item);
}
