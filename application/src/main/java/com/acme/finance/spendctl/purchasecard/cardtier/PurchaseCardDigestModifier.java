package com.acme.finance.spendctl.purchasecard.cardtier;

/** One step of the purchase card digest calculation. */
public interface PurchaseCardDigestModifier {
    String describe();

    double adjust(PurchaseCardDigest item, double value);
}
