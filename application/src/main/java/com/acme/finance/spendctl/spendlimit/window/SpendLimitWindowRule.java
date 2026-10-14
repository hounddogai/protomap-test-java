package com.acme.finance.spendctl.spendlimit.window;

import java.util.List;

/** A rule a spend limit window must pass. Check returns its problems, or none. */
public interface SpendLimitWindowRule {
    List<String> check(SpendLimitWindow item);
}
