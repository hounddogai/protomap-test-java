package com.acme.finance.fpna.planversion.reservation;

import java.util.List;

/** A rule a plan version preference must pass. Check returns its problems, or none. */
public interface PlanVersionPreferenceRule {
    List<String> check(PlanVersionPreference item);
}
