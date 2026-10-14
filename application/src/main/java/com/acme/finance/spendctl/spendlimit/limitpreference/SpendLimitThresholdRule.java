package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.List;

/** A rule a spend limit threshold must pass. Check returns its problems, or none. */
public interface SpendLimitThresholdRule {
    List<String> check(SpendLimitThreshold item);
}
