package com.acme.finance.fpna.headcountplan.milestone;

import java.util.List;

/** A rule a fallback headcount plan snapshot must pass. Check returns its problems, or none. */
public interface FallbackHeadcountPlanSnapshotRule {
    List<String> check(FallbackHeadcountPlanSnapshot item);
}
