package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import java.util.List;

/** A rule a cash position record must pass. Check returns its problems, or none. */
public interface CashPositionRecordRule {
    List<String> check(CashPositionRecord item);
}
