package com.acme.finance.fpna.allocation.manifest;

import java.util.List;

/** A rule a allocation checkpoint must pass. Check returns its problems, or none. */
public interface AllocationCheckpointRule {
    List<String> check(AllocationCheckpoint item);
}
