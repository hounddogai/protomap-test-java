package com.acme.finance.spendctl.spendlimit.digest;

import java.util.List;

/** A rule a weighted spend limit window must pass. Check returns its problems, or none. */
public interface WeightedSpendLimitWindowRule {
    List<String> check(WeightedSpendLimitWindow item);
}
