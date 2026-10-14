package com.acme.finance.fpna.planversion.slot;

import java.util.List;

/** A rule a batched plan version slot must pass. Check returns its problems, or none. */
public interface BatchedPlanVersionSlotRule {
    List<String> check(BatchedPlanVersionSlot item);
}
