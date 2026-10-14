package com.acme.finance.taxops.taxreturn.preference;

import java.util.List;

/** A rule a tax return preference must pass. Check returns its problems, or none. */
public interface TaxReturnPreferenceRule {
    List<String> check(TaxReturnPreference item);
}
