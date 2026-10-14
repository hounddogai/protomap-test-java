package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackPurchaseCardPolicyAdjuster(double step) implements FallbackPurchaseCardPolicyModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackPurchaseCardPolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}
