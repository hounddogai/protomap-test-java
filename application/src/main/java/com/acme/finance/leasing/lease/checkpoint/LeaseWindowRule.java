package com.acme.finance.leasing.lease.checkpoint;

import java.util.List;

/** A rule a lease window must pass. Check returns its problems, or none. */
public interface LeaseWindowRule {
    List<String> check(LeaseWindow item);
}
