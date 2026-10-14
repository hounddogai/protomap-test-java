package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.List;

/** A rule a batched spend limit target must pass. Check returns its problems, or none. */
public interface BatchedSpendLimitTargetRule {
    List<String> check(BatchedSpendLimitTarget item);
}
