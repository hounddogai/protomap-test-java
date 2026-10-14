package com.acme.finance.cashmgmt.cashposition.request;

import java.util.List;

/** A rule a cash position checkpoint must pass. Check returns its problems, or none. */
public interface CashPositionCheckpointRule {
    List<String> check(CashPositionCheckpoint item);
}
