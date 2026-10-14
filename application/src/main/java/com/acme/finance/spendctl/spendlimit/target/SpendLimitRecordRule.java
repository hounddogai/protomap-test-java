package com.acme.finance.spendctl.spendlimit.target;

import java.util.List;

/** A rule a spend limit record must pass. Check returns its problems, or none. */
public interface SpendLimitRecordRule {
    List<String> check(SpendLimitRecord item);
}
