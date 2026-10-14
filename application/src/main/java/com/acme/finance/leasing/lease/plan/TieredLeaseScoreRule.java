package com.acme.finance.leasing.lease.plan;

import java.util.List;

/** A rule a tiered lease score must pass. Check returns its problems, or none. */
public interface TieredLeaseScoreRule {
    List<String> check(TieredLeaseScore item);
}
