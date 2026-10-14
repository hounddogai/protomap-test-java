package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.List;

/** A rule a headcount plan variance must pass. Check returns its problems, or none. */
public interface HeadcountPlanVarianceRule {
    List<String> check(HeadcountPlanVariance item);
}
