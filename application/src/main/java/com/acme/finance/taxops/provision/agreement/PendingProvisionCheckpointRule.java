package com.acme.finance.taxops.provision.agreement;

import java.util.List;

/** A rule a pending provision checkpoint must pass. Check returns its problems, or none. */
public interface PendingProvisionCheckpointRule {
    List<String> check(PendingProvisionCheckpoint item);
}
