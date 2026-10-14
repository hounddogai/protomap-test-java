package com.acme.finance.leasing.lease.entry;

import java.util.List;

/** A rule a weighted lease checkpoint must pass. Check returns its problems, or none. */
public interface WeightedLeaseCheckpointRule {
    List<String> check(WeightedLeaseCheckpoint item);
}
