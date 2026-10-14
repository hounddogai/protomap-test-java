package com.acme.finance.spendctl.purchasecard.weightedcardtier;

/** One step of the fallback purchase card policy calculation. */
public interface FallbackPurchaseCardPolicyModifier {
    String describe();

    double adjust(FallbackPurchaseCardPolicy item, double value);
}
