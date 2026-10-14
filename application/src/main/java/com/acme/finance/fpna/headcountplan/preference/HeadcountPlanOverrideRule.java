package com.acme.finance.fpna.headcountplan.preference;

import java.util.List;

/** A rule a headcount plan override must pass. Check returns its problems, or none. */
public interface HeadcountPlanOverrideRule {
    List<String> check(HeadcountPlanOverride item);
}
