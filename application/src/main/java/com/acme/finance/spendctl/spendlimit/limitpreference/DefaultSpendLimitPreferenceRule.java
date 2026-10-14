package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.List;

/** A rule a default spend limit preference must pass. Check returns its problems, or none. */
public interface DefaultSpendLimitPreferenceRule {
    List<String> check(DefaultSpendLimitPreference item);
}
