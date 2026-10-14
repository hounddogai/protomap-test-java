package com.acme.finance.cashmgmt.cashposition.audit;

import java.util.List;

/** A rule a global cash position snapshot must pass. Check returns its problems, or none. */
public interface GlobalCashPositionSnapshotRule {
    List<String> check(GlobalCashPositionSnapshot item);
}
