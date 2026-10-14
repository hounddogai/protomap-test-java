package com.acme.finance.cashmgmt.cashposition.audit;

import java.util.List;

/** A rule a cash position rollup must pass. Check returns its problems, or none. */
public interface CashPositionRollupRule {
    List<String> check(CashPositionRollup item);
}
