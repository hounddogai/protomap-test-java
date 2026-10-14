package com.acme.finance.taxops.provision.checkpoint;

import java.util.List;

/** A rule a adaptive provision checkpoint must pass. Check returns its problems, or none. */
public interface AdaptiveProvisionCheckpointRule {
    List<String> check(AdaptiveProvisionCheckpoint item);
}
