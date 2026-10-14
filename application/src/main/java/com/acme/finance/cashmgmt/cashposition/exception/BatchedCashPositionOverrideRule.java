package com.acme.finance.cashmgmt.cashposition.exception;

import java.util.List;

/** A rule a batched cash position override must pass. Check returns its problems, or none. */
public interface BatchedCashPositionOverrideRule {
    List<String> check(BatchedCashPositionOverride item);
}
