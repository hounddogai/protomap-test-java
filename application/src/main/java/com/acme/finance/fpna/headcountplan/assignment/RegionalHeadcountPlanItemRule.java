package com.acme.finance.fpna.headcountplan.assignment;

import java.util.List;

/** A rule a regional headcount plan item must pass. Check returns its problems, or none. */
public interface RegionalHeadcountPlanItemRule {
    List<String> check(RegionalHeadcountPlanItem item);
}
