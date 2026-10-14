package com.acme.finance.cashmgmt.cashposition.request;

import java.util.List;

/** A rule a cash position profile must pass. Check returns its problems, or none. */
public interface CashPositionProfileRule {
    List<String> check(CashPositionProfile item);
}
