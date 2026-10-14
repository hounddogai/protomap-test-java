package com.acme.finance.leasing.lease.rollup;

import java.util.List;

/** A rule a lease target must pass. Check returns its problems, or none. */
public interface LeaseTargetRule {
    List<String> check(LeaseTarget item);
}
