package com.acme.finance.cashmgmt.cashposition.overrideitem;

import java.util.List;

/** A rule a cash position override must pass. Check returns its problems, or none. */
public interface CashPositionOverrideRule {
    List<String> check(CashPositionOverride item);
}
