package com.acme.finance.spendctl.spendlimit.limitrule;

import java.util.List;

/** A rule a legacy spend limit window must pass. Check returns its problems, or none. */
public interface LegacySpendLimitWindowRule {
    List<String> check(LegacySpendLimitWindow item);
}
