package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.List;

/** A rule a headcount plan group must pass. Check returns its problems, or none. */
public interface HeadcountPlanGroupRule {
    List<String> check(HeadcountPlanGroup item);
}
