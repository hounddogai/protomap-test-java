package com.acme.finance.fpna.headcountplan.preference;

import java.util.List;

/** A rule a headcount plan preference must pass. Check returns its problems, or none. */
public interface HeadcountPlanPreferenceRule {
    List<String> check(HeadcountPlanPreference item);
}
