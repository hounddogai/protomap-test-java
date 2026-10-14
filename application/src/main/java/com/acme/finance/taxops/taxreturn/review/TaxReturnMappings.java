package com.acme.finance.taxops.taxreturn.review;

import java.util.ArrayList;

public final class TaxReturnMappings {
    private TaxReturnMappings() {}

    /** Starts a tax return mapping in status proposed. */
    public static TaxReturnMapping newTaxReturnMapping(String code, String label) {
        return new TaxReturnMapping(
                code,
                label,
                "",
                0.0,
                false,
                "",
                0,
                0.0,
                false,
                0,
                new ArrayList<>(),
                TaxReturnMappingStatus.PROPOSED);
    }
}
