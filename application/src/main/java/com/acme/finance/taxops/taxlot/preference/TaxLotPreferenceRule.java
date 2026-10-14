package com.acme.finance.taxops.taxlot.preference;

import java.util.List;

/** A rule a tax lot preference must pass. Check returns its problems, or none. */
public interface TaxLotPreferenceRule {
    List<String> check(TaxLotPreference item);
}
