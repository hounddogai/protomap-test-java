package com.acme.finance.cashmgmt.cashposition.target;

import java.util.List;

/** A rule a manual cash position bundle must pass. Check returns its problems, or none. */
public interface ManualCashPositionBundleRule {
    List<String> check(ManualCashPositionBundle item);
}
