package com.acme.finance.taxops.provision.allocation;

import java.util.List;

/** A rule a provision checkpoint must pass. Check returns its problems, or none. */
public interface ProvisionCheckpointRule {
    List<String> check(ProvisionCheckpoint item);
}
