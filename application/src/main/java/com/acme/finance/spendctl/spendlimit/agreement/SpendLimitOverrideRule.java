package com.acme.finance.spendctl.spendlimit.agreement;

import java.util.List;

/** A rule a spend limit override must pass. Check returns its problems, or none. */
public interface SpendLimitOverrideRule {
    List<String> check(SpendLimitOverride item);
}
