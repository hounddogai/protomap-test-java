package com.acme.finance.spendctl.spendlimit.profile;

import java.util.List;

/** A rule a spend limit profile must pass. Check returns its problems, or none. */
public interface SpendLimitProfileRule {
    List<String> check(SpendLimitProfile item);
}
