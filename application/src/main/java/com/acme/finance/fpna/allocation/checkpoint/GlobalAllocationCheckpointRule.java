package com.acme.finance.fpna.allocation.checkpoint;

import java.util.List;

/** A rule a global allocation checkpoint must pass. Check returns its problems, or none. */
public interface GlobalAllocationCheckpointRule {
    List<String> check(GlobalAllocationCheckpoint item);
}
