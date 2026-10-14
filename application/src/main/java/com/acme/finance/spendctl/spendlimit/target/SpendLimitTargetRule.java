package com.acme.finance.spendctl.spendlimit.target;

import java.util.List;

/** A rule a spend limit target must pass. Check returns its problems, or none. */
public interface SpendLimitTargetRule {
    List<String> check(SpendLimitTarget item);
}
