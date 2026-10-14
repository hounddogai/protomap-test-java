package com.acme.finance.fpna.headcountplan.forecast;

import java.util.List;

/** A rule a headcount plan mapping must pass. Check returns its problems, or none. */
public interface HeadcountPlanMappingRule {
    List<String> check(HeadcountPlanMapping item);
}
