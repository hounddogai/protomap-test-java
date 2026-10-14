package com.acme.finance.cashmgmt.cashposition.target;

import java.util.List;

/** A rule a cash position manifest must pass. Check returns its problems, or none. */
public interface CashPositionManifestRule {
    List<String> check(CashPositionManifest item);
}
