package com.acme.finance.leasing.lease.threshold;

import java.util.List;

/** A rule a default lease target must pass. Check returns its problems, or none. */
public interface DefaultLeaseTargetRule {
    List<String> check(DefaultLeaseTarget item);
}
