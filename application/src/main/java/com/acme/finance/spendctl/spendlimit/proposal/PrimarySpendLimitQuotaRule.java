package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.List;

/** A rule a primary spend limit quota must pass. Check returns its problems, or none. */
public interface PrimarySpendLimitQuotaRule {
    List<String> check(PrimarySpendLimitQuota item);
}
