package com.acme.finance.fpna.headcountplan.template;

import java.util.List;

/** A rule a headcount plan template must pass. Check returns its problems, or none. */
public interface HeadcountPlanTemplateRule {
    List<String> check(HeadcountPlanTemplate item);
}
