package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.List;

/** A rule a scheduled cash position bundle must pass. Check returns its problems, or none. */
public interface ScheduledCashPositionBundleRule {
    List<String> check(ScheduledCashPositionBundle item);
}
