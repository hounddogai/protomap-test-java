package com.acme.finance.leasing.renewal.review;

import java.util.List;

/** A rule a pending renewal checkpoint must pass. Check returns its problems, or none. */
public interface PendingRenewalCheckpointRule {
    List<String> check(PendingRenewalCheckpoint item);
}
