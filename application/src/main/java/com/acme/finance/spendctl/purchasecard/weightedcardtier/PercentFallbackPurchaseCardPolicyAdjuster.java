package com.acme.finance.spendctl.purchasecard.weightedcardtier;

public record PercentFallbackPurchaseCardPolicyAdjuster(double percent) implements FallbackPurchaseCardPolicyModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackPurchaseCardPolicy item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
