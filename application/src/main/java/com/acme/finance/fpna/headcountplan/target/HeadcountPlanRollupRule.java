package com.acme.finance.fpna.headcountplan.target;

import java.util.List;

/** A rule a headcount plan rollup must pass. Check returns its problems, or none. */
public interface HeadcountPlanRollupRule {
    List<String> check(HeadcountPlanRollup item);
}
