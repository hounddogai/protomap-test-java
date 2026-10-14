package com.acme.finance.leasing.lease.checkpoint;

import java.util.List;

/** A rule a lease checkpoint must pass. Check returns its problems, or none. */
public interface LeaseCheckpointRule {
    List<String> check(LeaseCheckpoint item);
}
