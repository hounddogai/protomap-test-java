package com.acme.finance.spendctl.spendlimit.profile;

import java.util.List;

/** A rule a spend limit request must pass. Check returns its problems, or none. */
public interface SpendLimitRequestRule {
    List<String> check(SpendLimitRequest item);
}
