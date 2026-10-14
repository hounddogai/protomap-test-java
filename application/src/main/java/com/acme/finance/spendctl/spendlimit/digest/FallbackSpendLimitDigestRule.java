package com.acme.finance.spendctl.spendlimit.digest;

import java.util.List;

/** A rule a fallback spend limit digest must pass. Check returns its problems, or none. */
public interface FallbackSpendLimitDigestRule {
    List<String> check(FallbackSpendLimitDigest item);
}
