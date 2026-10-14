package com.acme.finance.cashmgmt.pool.segment;

import java.util.List;

/** A rule a batched pool slot must pass. Check returns its problems, or none. */
public interface BatchedPoolSlotRule {
    List<String> check(BatchedPoolSlot item);
}
