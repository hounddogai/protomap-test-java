package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.List;

/** A rule a spend limit score must pass. Check returns its problems, or none. */
public interface SpendLimitScoreRule {
    List<String> check(SpendLimitScore item);
}
