package com.acme.finance.fpna.headcountplan.planledger;

import java.util.List;

/** A rule a scheduled headcount plan override must pass. Check returns its problems, or none. */
public interface ScheduledHeadcountPlanOverrideRule {
    List<String> check(ScheduledHeadcountPlanOverride item);
}
