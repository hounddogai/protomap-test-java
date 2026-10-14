package com.acme.finance.leasing.lease.leasethreshold;

import java.util.List;

/** A rule a seasonal lease threshold must pass. Check returns its problems, or none. */
public interface SeasonalLeaseThresholdRule {
    List<String> check(SeasonalLeaseThreshold item);
}
