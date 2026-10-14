package com.acme.finance.taxops.nexus.checkpoint;

import java.util.List;

/** A rule a nexus checkpoint must pass. Check returns its problems, or none. */
public interface NexusCheckpointRule {
    List<String> check(NexusCheckpoint item);
}
