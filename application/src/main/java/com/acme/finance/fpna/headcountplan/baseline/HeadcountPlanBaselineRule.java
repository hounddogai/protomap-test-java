package com.acme.finance.fpna.headcountplan.baseline;

import java.util.List;

/** A rule a headcount plan baseline must pass. Check returns its problems, or none. */
public interface HeadcountPlanBaselineRule {
    List<String> check(HeadcountPlanBaseline item);
}
