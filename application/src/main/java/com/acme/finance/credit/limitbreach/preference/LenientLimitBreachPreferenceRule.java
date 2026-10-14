package com.acme.finance.credit.limitbreach.preference;

import java.util.List;

/** A rule a lenient limit breach preference must pass. Check returns its problems, or none. */
public interface LenientLimitBreachPreferenceRule {
    List<String> check(LenientLimitBreachPreference item);
}
