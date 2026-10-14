package com.acme.finance.spendctl.spendlimit.rule;

import java.util.List;

/** A rule a spend limit batch must pass. Check returns its problems, or none. */
public interface SpendLimitBatchRule {
    List<String> check(SpendLimitBatch item);
}
