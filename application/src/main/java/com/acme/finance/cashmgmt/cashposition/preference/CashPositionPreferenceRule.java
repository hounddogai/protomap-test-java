package com.acme.finance.cashmgmt.cashposition.preference;

import java.util.List;

/** A rule a cash position preference must pass. Check returns its problems, or none. */
public interface CashPositionPreferenceRule {
    List<String> check(CashPositionPreference item);
}
