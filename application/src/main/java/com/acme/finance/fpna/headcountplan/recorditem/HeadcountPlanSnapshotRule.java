package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.List;

/** A rule a headcount plan snapshot must pass. Check returns its problems, or none. */
public interface HeadcountPlanSnapshotRule {
    List<String> check(HeadcountPlanSnapshot item);
}
