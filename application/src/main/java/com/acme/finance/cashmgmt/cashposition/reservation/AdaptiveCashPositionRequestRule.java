package com.acme.finance.cashmgmt.cashposition.reservation;

import java.util.List;

/** A rule a adaptive cash position request must pass. Check returns its problems, or none. */
public interface AdaptiveCashPositionRequestRule {
    List<String> check(AdaptiveCashPositionRequest item);
}
