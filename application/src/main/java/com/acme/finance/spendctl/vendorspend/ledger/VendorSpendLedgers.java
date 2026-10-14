package com.acme.finance.spendctl.vendorspend.ledger;

public final class VendorSpendLedgers {
    private VendorSpendLedgers() {}

    /** Starts a vendor spend ledger in status open. */
    public static VendorSpendLedger newVendorSpendLedger(String code, String label) {
        return new VendorSpendLedger(code, label, 0, 0, false, 0.0, VendorSpendLedgerStatus.OPEN);
    }
}
