package com.acme.finance.spendctl.purchasecard.weightedcardtier;

public record MinimumFallbackPurchaseCardPolicyAdjuster(double minimum) implements FallbackPurchaseCardPolicyModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackPurchaseCardPolicy item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
