package com.acme.finance.taxops.taxlot.profile;

import java.util.HashMap;

public final class TaxLotProfiles {
    private TaxLotProfiles() {}

    /** Starts a tax lot profile in status requested. */
    public static TaxLotProfile newTaxLotProfile(String code, String title) {
        return new TaxLotProfile(
                code,
                title,
                0,
                0.0,
                0.0,
                0,
                "",
                "",
                new HashMap<>(),
                "",
                0.0,
                TaxLotProfileStatus.REQUESTED);
    }
}
