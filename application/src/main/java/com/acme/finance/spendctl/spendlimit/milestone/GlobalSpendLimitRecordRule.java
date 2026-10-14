package com.acme.finance.spendctl.spendlimit.milestone;

import java.util.List;

/** A rule a global spend limit record must pass. Check returns its problems, or none. */
public interface GlobalSpendLimitRecordRule {
    List<String> check(GlobalSpendLimitRecord item);
}
