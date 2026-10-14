package com.acme.finance.cashmgmt.cashposition.request;

import java.util.List;

/** A rule a cash position target must pass. Check returns its problems, or none. */
public interface CashPositionTargetRule {
    List<String> check(CashPositionTarget item);
}
