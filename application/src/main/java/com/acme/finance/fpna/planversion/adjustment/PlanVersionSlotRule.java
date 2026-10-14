package com.acme.finance.fpna.planversion.adjustment;

import java.util.List;

/** A rule a plan version slot must pass. Check returns its problems, or none. */
public interface PlanVersionSlotRule {
    List<String> check(PlanVersionSlot item);
}
