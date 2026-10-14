package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.List;

/** A rule a pending headcount plan override must pass. Check returns its problems, or none. */
public interface PendingHeadcountPlanOverrideRule {
    List<String> check(PendingHeadcountPlanOverride item);
}
