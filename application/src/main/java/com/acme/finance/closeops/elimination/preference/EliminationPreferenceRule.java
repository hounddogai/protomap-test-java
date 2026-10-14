package com.acme.finance.closeops.elimination.preference;

import java.util.List;

/** A rule a elimination preference must pass. Check returns its problems, or none. */
public interface EliminationPreferenceRule {
    List<String> check(EliminationPreference item);
}
