package com.acme.finance.cashmgmt.cashposition.draft;

import java.util.List;

/** A rule a lenient cash position score must pass. Check returns its problems, or none. */
public interface LenientCashPositionScoreRule {
    List<String> check(LenientCashPositionScore item);
}
