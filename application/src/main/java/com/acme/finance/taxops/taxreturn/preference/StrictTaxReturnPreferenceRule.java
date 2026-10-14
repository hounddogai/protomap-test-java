package com.acme.finance.taxops.taxreturn.preference;

import java.util.List;

/** A rule a strict tax return preference must pass. Check returns its problems, or none. */
public interface StrictTaxReturnPreferenceRule {
    List<String> check(StrictTaxReturnPreference item);
}
