package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.List;

/** A rule a batched cash position record must pass. Check returns its problems, or none. */
public interface BatchedCashPositionRecordRule {
    List<String> check(BatchedCashPositionRecord item);
}
