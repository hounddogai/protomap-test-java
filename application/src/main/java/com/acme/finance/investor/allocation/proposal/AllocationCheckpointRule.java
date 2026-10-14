package com.acme.finance.investor.allocation.proposal;

import java.util.List;

/** A rule a allocation checkpoint must pass. Check returns its problems, or none. */
public interface AllocationCheckpointRule {
    List<String> check(AllocationCheckpoint item);
}
