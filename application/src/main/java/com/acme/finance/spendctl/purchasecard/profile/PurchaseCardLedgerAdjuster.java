package com.acme.finance.spendctl.purchasecard.profile;

/** One step of the purchase card ledger calculation. */
public interface PurchaseCardLedgerAdjuster {
    String describe();

    double adjust(PurchaseCardLedger item, double value);
}
