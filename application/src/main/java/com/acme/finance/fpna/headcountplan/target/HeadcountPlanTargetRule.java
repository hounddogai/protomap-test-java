package com.acme.finance.fpna.headcountplan.target;

import java.util.List;

/** A rule a headcount plan target must pass. Check returns its problems, or none. */
public interface HeadcountPlanTargetRule {
    List<String> check(HeadcountPlanTarget item);
}
