package com.acme.finance.spendctl.spendlimit.overrideitem;

import java.util.List;

/** A rule a global spend limit override must pass. Check returns its problems, or none. */
public interface GlobalSpendLimitOverrideRule {
    List<String> check(GlobalSpendLimitOverride item);
}
