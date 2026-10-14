package com.acme.finance.investor.nav.preference;

import java.util.List;

/** A rule a default nav preference must pass. Check returns its problems, or none. */
public interface DefaultNavPreferenceRule {
    List<String> check(DefaultNavPreference item);
}
