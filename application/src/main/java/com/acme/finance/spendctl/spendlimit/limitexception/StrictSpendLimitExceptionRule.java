package com.acme.finance.spendctl.spendlimit.limitexception;

import java.util.List;

/** A rule a strict spend limit exception must pass. Check returns its problems, or none. */
public interface StrictSpendLimitExceptionRule {
    List<String> check(StrictSpendLimitException item);
}
