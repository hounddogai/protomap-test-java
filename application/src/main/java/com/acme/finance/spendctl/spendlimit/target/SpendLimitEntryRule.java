package com.acme.finance.spendctl.spendlimit.target;

import java.util.List;

/** A rule a spend limit entry must pass. Check returns its problems, or none. */
public interface SpendLimitEntryRule {
    List<String> check(SpendLimitEntry item);
}
