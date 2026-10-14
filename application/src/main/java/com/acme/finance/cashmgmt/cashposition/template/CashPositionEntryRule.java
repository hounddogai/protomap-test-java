package com.acme.finance.cashmgmt.cashposition.template;

import java.util.List;

/** A rule a cash position entry must pass. Check returns its problems, or none. */
public interface CashPositionEntryRule {
    List<String> check(CashPositionEntry item);
}
