package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.List;

/** A rule a fallback spend limit bundle must pass. Check returns its problems, or none. */
public interface FallbackSpendLimitBundleRule {
    List<String> check(FallbackSpendLimitBundle item);
}
