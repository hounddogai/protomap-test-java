package com.acme.finance.spendctl.spendlimit.notice;

import java.util.List;

/** A rule a default spend limit quota must pass. Check returns its problems, or none. */
public interface DefaultSpendLimitQuotaRule {
    List<String> check(DefaultSpendLimitQuota item);
}
