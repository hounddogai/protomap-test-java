package com.acme.finance.cashmgmt.cashposition.exception;

import java.util.List;

/** A rule a cash position adjustment must pass. Check returns its problems, or none. */
public interface CashPositionAdjustmentRule {
    List<String> check(CashPositionAdjustment item);
}
