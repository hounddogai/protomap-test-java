package com.acme.finance.fpna.headcountplan.baseline;

import java.util.List;

/** A rule a headcount plan item must pass. Check returns its problems, or none. */
public interface HeadcountPlanItemRule {
    List<String> check(HeadcountPlanItem item);
}
