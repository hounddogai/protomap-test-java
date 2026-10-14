package com.acme.finance.leasing.lease.slot;

import java.util.List;

/** A rule a manual lease rollup must pass. Check returns its problems, or none. */
public interface ManualLeaseRollupRule {
    List<String> check(ManualLeaseRollup item);
}
