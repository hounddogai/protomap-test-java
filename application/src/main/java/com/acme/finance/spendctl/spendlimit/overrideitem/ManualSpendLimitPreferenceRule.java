package com.acme.finance.spendctl.spendlimit.overrideitem;

import java.util.List;

/** A rule a manual spend limit preference must pass. Check returns its problems, or none. */
public interface ManualSpendLimitPreferenceRule {
    List<String> check(ManualSpendLimitPreference item);
}
