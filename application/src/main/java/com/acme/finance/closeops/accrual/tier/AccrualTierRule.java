package com.acme.finance.closeops.accrual.tier;

import java.util.List;

/** A rule a accrual tier must pass. Check returns its problems, or none. */
public interface AccrualTierRule {
    List<String> check(AccrualTier item);
}
