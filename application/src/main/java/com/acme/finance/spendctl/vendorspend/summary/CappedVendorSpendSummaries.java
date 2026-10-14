package com.acme.finance.spendctl.vendorspend.summary;

import java.util.ArrayList;

public final class CappedVendorSpendSummaries {
    private CappedVendorSpendSummaries() {}

    /** Starts a capped vendor spend summary in status open. */
    public static CappedVendorSpendSummary newCappedVendorSpendSummary(String code, String name) {
        return new CappedVendorSpendSummary(
                code,
                name,
                0.0,
                new ArrayList<>(),
                "",
                CappedVendorSpendSummaryStatus.OPEN);
    }
}
