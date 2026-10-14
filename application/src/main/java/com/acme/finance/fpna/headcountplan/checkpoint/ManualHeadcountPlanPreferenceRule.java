package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.List;

/** A rule a manual headcount plan preference must pass. Check returns its problems, or none. */
public interface ManualHeadcountPlanPreferenceRule {
    List<String> check(ManualHeadcountPlanPreference item);
}
