package com.acme.finance.investor.nav.slot;

import java.util.List;

/** A rule a nav preference must pass. Check returns its problems, or none. */
public interface NavPreferenceRule {
    List<String> check(NavPreference item);
}
