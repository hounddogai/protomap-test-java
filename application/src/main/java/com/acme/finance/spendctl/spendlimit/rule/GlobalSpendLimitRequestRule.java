package com.acme.finance.spendctl.spendlimit.rule;

import java.util.List;

/** A rule a global spend limit request must pass. Check returns its problems, or none. */
public interface GlobalSpendLimitRequestRule {
    List<String> check(GlobalSpendLimitRequest item);
}
