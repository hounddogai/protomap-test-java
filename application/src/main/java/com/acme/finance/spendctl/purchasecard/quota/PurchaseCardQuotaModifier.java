package com.acme.finance.spendctl.purchasecard.quota;

/** One step of the purchase card quota calculation. */
public interface PurchaseCardQuotaModifier {
    String describe();

    double adjust(PurchaseCardQuota item, double value);
}
