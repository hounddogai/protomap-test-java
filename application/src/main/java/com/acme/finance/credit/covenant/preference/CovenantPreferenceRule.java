package com.acme.finance.credit.covenant.preference;

import java.util.List;

/** A rule a covenant preference must pass. Check returns its problems, or none. */
public interface CovenantPreferenceRule {
    List<String> check(CovenantPreference item);
}
