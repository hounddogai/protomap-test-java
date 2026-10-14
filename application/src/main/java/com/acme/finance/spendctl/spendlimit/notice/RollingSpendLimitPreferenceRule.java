package com.acme.finance.spendctl.spendlimit.notice;

import java.util.List;

/** A rule a rolling spend limit preference must pass. Check returns its problems, or none. */
public interface RollingSpendLimitPreferenceRule {
    List<String> check(RollingSpendLimitPreference item);
}
