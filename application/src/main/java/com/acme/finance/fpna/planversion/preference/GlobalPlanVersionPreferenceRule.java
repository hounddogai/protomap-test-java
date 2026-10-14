package com.acme.finance.fpna.planversion.preference;

import java.util.List;

/** A rule a global plan version preference must pass. Check returns its problems, or none. */
public interface GlobalPlanVersionPreferenceRule {
    List<String> check(GlobalPlanVersionPreference item);
}
