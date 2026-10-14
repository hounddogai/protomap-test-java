package com.acme.finance.credit.covenant.metric;

import java.util.List;

/** A rule a seasonal covenant preference must pass. Check returns its problems, or none. */
public interface SeasonalCovenantPreferenceRule {
    List<String> check(SeasonalCovenantPreference item);
}
