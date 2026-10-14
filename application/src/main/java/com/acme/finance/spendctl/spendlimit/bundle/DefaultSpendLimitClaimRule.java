package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.List;

/** A rule a default spend limit claim must pass. Check returns its problems, or none. */
public interface DefaultSpendLimitClaimRule {
    List<String> check(DefaultSpendLimitClaim item);
}
