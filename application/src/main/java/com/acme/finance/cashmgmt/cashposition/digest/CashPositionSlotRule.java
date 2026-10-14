package com.acme.finance.cashmgmt.cashposition.digest;

import java.util.List;

/** A rule a cash position slot must pass. Check returns its problems, or none. */
public interface CashPositionSlotRule {
    List<String> check(CashPositionSlot item);
}
