package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.List;

/** A rule a global spend limit group must pass. Check returns its problems, or none. */
public interface GlobalSpendLimitGroupRule {
    List<String> check(GlobalSpendLimitGroup item);
}
