package com.acme.finance.spendctl.vendorspend.review;

public final class RegionalVendorSpendLedgers {
    private RegionalVendorSpendLedgers() {}

    /** Starts a regional vendor spend ledger in status idle. */
    public static RegionalVendorSpendLedger newRegionalVendorSpendLedger(String code, String name) {
        return new RegionalVendorSpendLedger(code, name, 0, "", 0.0, 0.0, RegionalVendorSpendLedgerStatus.IDLE);
    }
}
