package com.acme.finance.spendctl.purchasecard.cardscore;

/** One step of the tiered purchase card score calculation. */
public interface TieredPurchaseCardScoreModifier {
    String describe();

    double adjust(TieredPurchaseCardScore item, double value);
}
