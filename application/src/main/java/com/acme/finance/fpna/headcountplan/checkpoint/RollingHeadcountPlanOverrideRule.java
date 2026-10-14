package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.List;

/** A rule a rolling headcount plan override must pass. Check returns its problems, or none. */
public interface RollingHeadcountPlanOverrideRule {
    List<String> check(RollingHeadcountPlanOverride item);
}
