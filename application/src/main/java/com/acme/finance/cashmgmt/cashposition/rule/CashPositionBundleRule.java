package com.acme.finance.cashmgmt.cashposition.rule;

import java.util.List;

/** A rule a cash position bundle must pass. Check returns its problems, or none. */
public interface CashPositionBundleRule {
    List<String> check(CashPositionBundle item);
}
