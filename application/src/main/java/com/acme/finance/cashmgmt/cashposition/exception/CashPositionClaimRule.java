package com.acme.finance.cashmgmt.cashposition.exception;

import java.util.List;

/** A rule a cash position claim must pass. Check returns its problems, or none. */
public interface CashPositionClaimRule {
    List<String> check(CashPositionClaim item);
}
