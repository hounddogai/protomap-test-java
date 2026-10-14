package com.acme.finance.leasing.lease.slot;

import java.util.List;

/** A rule a lease tier must pass. Check returns its problems, or none. */
public interface LeaseTierRule {
    List<String> check(LeaseTier item);
}
