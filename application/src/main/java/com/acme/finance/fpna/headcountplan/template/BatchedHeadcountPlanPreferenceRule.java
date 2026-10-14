package com.acme.finance.fpna.headcountplan.template;

import java.util.List;

/** A rule a batched headcount plan preference must pass. Check returns its problems, or none. */
public interface BatchedHeadcountPlanPreferenceRule {
    List<String> check(BatchedHeadcountPlanPreference item);
}
