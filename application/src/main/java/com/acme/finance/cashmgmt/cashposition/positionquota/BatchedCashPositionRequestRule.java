package com.acme.finance.cashmgmt.cashposition.positionquota;

import java.util.List;

/** A rule a batched cash position request must pass. Check returns its problems, or none. */
public interface BatchedCashPositionRequestRule {
    List<String> check(BatchedCashPositionRequest item);
}
