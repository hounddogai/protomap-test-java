package com.acme.finance.spendctl.spendlimit.preference;

import java.util.List;

/** A rule a spend limit preference must pass. Check returns its problems, or none. */
public interface SpendLimitPreferenceRule {
    List<String> check(SpendLimitPreference item);
}
