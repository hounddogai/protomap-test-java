package com.acme.finance.fpna.allocation.window;

import java.util.List;

/** A rule a batched allocation snapshot must pass. Check returns its problems, or none. */
public interface BatchedAllocationSnapshotRule {
    List<String> check(BatchedAllocationSnapshot item);
}
