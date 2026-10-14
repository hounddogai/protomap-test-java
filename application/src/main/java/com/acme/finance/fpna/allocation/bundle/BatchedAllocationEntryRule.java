package com.acme.finance.fpna.allocation.bundle;

import java.util.List;

/** A rule a batched allocation entry must pass. Check returns its problems, or none. */
public interface BatchedAllocationEntryRule {
    List<String> check(BatchedAllocationEntry item);
}
