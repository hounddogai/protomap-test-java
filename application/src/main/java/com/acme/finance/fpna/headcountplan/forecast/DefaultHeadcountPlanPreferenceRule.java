package com.acme.finance.fpna.headcountplan.forecast;

import java.util.List;

/** A rule a default headcount plan preference must pass. Check returns its problems, or none. */
public interface DefaultHeadcountPlanPreferenceRule {
    List<String> check(DefaultHeadcountPlanPreference item);
}
