package com.acme.finance.leasing.lease.threshold;

import java.util.List;

/** A rule a lease score must pass. Check returns its problems, or none. */
public interface LeaseScoreRule {
    List<String> check(LeaseScore item);
}
