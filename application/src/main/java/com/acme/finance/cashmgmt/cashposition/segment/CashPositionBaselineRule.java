package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.List;

/** A rule a cash position baseline must pass. Check returns its problems, or none. */
public interface CashPositionBaselineRule {
    List<String> check(CashPositionBaseline item);
}
