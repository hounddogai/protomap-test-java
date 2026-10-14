package com.acme.finance.spendctl.spendlimit.digest;

import java.util.List;

/** A rule a primary spend limit digest must pass. Check returns its problems, or none. */
public interface PrimarySpendLimitDigestRule {
    List<String> check(PrimarySpendLimitDigest item);
}
