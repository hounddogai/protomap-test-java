package com.acme.finance.cashmgmt.cashposition.rule;

import java.util.List;

/** A rule a cash position score must pass. Check returns its problems, or none. */
public interface CashPositionScoreRule {
    List<String> check(CashPositionScore item);
}
