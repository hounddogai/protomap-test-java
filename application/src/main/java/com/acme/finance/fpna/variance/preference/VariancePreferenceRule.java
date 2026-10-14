package com.acme.finance.fpna.variance.preference;

import java.util.List;

/** A rule a variance preference must pass. Check returns its problems, or none. */
public interface VariancePreferenceRule {
    List<String> check(VariancePreference item);
}
