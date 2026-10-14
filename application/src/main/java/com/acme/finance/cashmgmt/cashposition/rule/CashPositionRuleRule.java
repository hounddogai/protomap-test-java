package com.acme.finance.cashmgmt.cashposition.rule;

import java.util.List;

/** A rule a cash position rule must pass. Check returns its problems, or none. */
public interface CashPositionRuleRule {
    List<String> check(CashPositionRule item);
}
