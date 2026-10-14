package com.acme.finance.revrec.performanceobligation.preference;

import java.util.List;

/** A rule a performance obligation preference must pass. Check returns its problems, or none. */
public interface PerformanceObligationPreferenceRule {
    List<String> check(PerformanceObligationPreference item);
}
