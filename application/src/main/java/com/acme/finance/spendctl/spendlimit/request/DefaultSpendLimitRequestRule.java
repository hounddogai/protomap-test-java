package com.acme.finance.spendctl.spendlimit.request;

import java.util.List;

/** A rule a default spend limit request must pass. Check returns its problems, or none. */
public interface DefaultSpendLimitRequestRule {
    List<String> check(DefaultSpendLimitRequest item);
}
