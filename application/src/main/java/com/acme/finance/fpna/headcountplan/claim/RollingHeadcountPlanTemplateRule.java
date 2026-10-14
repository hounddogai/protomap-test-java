package com.acme.finance.fpna.headcountplan.claim;

import java.util.List;

/** A rule a rolling headcount plan template must pass. Check returns its problems, or none. */
public interface RollingHeadcountPlanTemplateRule {
    List<String> check(RollingHeadcountPlanTemplate item);
}
