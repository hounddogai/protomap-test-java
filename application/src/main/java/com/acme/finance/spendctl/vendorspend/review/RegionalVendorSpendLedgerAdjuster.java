package com.acme.finance.spendctl.vendorspend.review;

/** One step of the regional vendor spend ledger calculation. */
public interface RegionalVendorSpendLedgerAdjuster {
    String describe();

    double adjust(RegionalVendorSpendLedger item, double value);
}
