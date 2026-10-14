package com.acme.finance.taxops.withholding.withholdingrule;

public record MinimumTieredWithholdingRuleAdjuster(double minimum) implements TieredWithholdingRuleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredWithholdingRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
