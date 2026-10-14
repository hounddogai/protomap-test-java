package com.acme.finance.cashmgmt.cashposition.checkpoint;

import java.util.List;

/** A rule a cash position window must pass. Check returns its problems, or none. */
public interface CashPositionWindowRule {
    List<String> check(CashPositionWindow item);
}
