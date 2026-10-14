package com.acme.finance.cashmgmt.cashposition.metric;

import java.util.List;

/** A rule a cash position snapshot must pass. Check returns its problems, or none. */
public interface CashPositionSnapshotRule {
    List<String> check(CashPositionSnapshot item);
}
