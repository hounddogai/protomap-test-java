package com.acme.finance.taxops.taxreturn.policy;

import java.util.ArrayList;

public final class TaxReturnRequests {
    private TaxReturnRequests() {}

    /** Starts a tax return request in status planned. */
    public static TaxReturnRequest newTaxReturnRequest(String code, String title) {
        return new TaxReturnRequest(
                code,
                title,
                0.0,
                "",
                new ArrayList<>(),
                0,
                "",
                "",
                0.0,
                0,
                0,
                TaxReturnRequestStatus.PLANNED);
    }
}
