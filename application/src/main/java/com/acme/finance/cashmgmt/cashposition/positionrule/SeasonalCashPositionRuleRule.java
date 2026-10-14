package com.acme.finance.cashmgmt.cashposition.positionrule;

import java.util.List;

/** A rule a seasonal cash position rule must pass. Check returns its problems, or none. */
public interface SeasonalCashPositionRuleRule {
    List<String> check(SeasonalCashPositionRule item);
}
