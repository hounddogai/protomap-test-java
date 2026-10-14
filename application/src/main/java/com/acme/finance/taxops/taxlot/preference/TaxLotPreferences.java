package com.acme.finance.taxops.taxlot.preference;

import java.util.ArrayList;

public final class TaxLotPreferences {
    private TaxLotPreferences() {}

    /** Starts a tax lot preference in status idle. */
    public static TaxLotPreference newTaxLotPreference(String code, String title) {
        return new TaxLotPreference(
                code,
                title,
                new ArrayList<>(),
                0.0,
                0,
                "",
                "",
                0,
                0.0,
                TaxLotPreferenceStatus.IDLE);
    }
}
