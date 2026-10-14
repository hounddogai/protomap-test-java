package com.acme.finance.spendctl.spendlimit.request;

import java.util.List;

/** A rule a spend limit bundle must pass. Check returns its problems, or none. */
public interface SpendLimitBundleRule {
    List<String> check(SpendLimitBundle item);
}
