package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.List;

/** A rule a pending cash position bundle must pass. Check returns its problems, or none. */
public interface PendingCashPositionBundleRule {
    List<String> check(PendingCashPositionBundle item);
}
