package com.acme.finance.spendctl.purchasecard.weightedcardtier;

public record CapFallbackPurchaseCardPolicyAdjuster(double cap) implements FallbackPurchaseCardPolicyModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackPurchaseCardPolicy item, double value) {
        return Math.min(value, cap);
    }
}
