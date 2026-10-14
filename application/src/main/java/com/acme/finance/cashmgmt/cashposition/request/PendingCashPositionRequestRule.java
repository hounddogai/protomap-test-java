package com.acme.finance.cashmgmt.cashposition.request;

import java.util.List;

/** A rule a pending cash position request must pass. Check returns its problems, or none. */
public interface PendingCashPositionRequestRule {
    List<String> check(PendingCashPositionRequest item);
}
