package com.acme.finance.leasing.lease.threshold;

import java.util.List;

/** A rule a lease threshold must pass. Check returns its problems, or none. */
public interface LeaseThresholdRule {
    List<String> check(LeaseThreshold item);
}
