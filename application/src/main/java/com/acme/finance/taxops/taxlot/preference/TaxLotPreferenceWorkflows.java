package com.acme.finance.taxops.taxlot.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TaxLotPreferenceWorkflows {
    private TaxLotPreferenceWorkflows() {}

    public static TaxLotPreferenceManager newTaxLotPreferenceManager(TaxLotPreferenceStore store, Clock clock) {
        return new TaxLotPreferenceManager(
                store,
                TaxLotPreferenceRules.defaultTaxLotPreferenceValidator(),
                clock,
                new ArrayList<>());
    }
}
