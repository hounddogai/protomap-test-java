package com.acme.finance.spendctl.spendlimit.target;

import java.util.List;

/** A rule a spend limit digest must pass. Check returns its problems, or none. */
public interface SpendLimitDigestRule {
    List<String> check(SpendLimitDigest item);
}
