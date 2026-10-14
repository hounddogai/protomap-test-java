package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import java.util.List;

/** A rule a cash position segment must pass. Check returns its problems, or none. */
public interface CashPositionSegmentRule {
    List<String> check(CashPositionSegment item);
}
