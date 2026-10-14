package com.acme.finance.fpna.headcountplan.template;

import java.util.List;

/** A rule a lenient headcount plan override must pass. Check returns its problems, or none. */
public interface LenientHeadcountPlanOverrideRule {
    List<String> check(LenientHeadcountPlanOverride item);
}
