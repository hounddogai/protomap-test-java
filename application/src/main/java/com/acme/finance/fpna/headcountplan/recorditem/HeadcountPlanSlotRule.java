package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.List;

/** A rule a headcount plan slot must pass. Check returns its problems, or none. */
public interface HeadcountPlanSlotRule {
    List<String> check(HeadcountPlanSlot item);
}
