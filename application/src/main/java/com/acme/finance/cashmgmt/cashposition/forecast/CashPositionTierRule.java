package com.acme.finance.cashmgmt.cashposition.forecast;

import java.util.List;

/** A rule a cash position tier must pass. Check returns its problems, or none. */
public interface CashPositionTierRule {
    List<String> check(CashPositionTier item);
}
