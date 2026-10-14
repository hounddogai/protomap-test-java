package com.acme.finance.cashmgmt.cashposition.exception;

import java.util.List;

/** A rule a cash position exception must pass. Check returns its problems, or none. */
public interface CashPositionExceptionRule {
    List<String> check(CashPositionException item);
}
