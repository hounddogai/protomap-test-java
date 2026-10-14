package com.acme.finance.spendctl.spendlimit.estimate;

import java.util.List;

/** A rule a spend limit quota must pass. Check returns its problems, or none. */
public interface SpendLimitQuotaRule {
    List<String> check(SpendLimitQuota item);
}
