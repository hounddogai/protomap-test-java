package com.acme.finance.revrec.standaloneprice.preference;

import java.util.List;

/** A rule a standalone price preference must pass. Check returns its problems, or none. */
public interface StandalonePricePreferenceRule {
    List<String> check(StandalonePricePreference item);
}
