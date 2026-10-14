package com.acme.finance.taxops.withholding.withholdingrule;

public record PercentTieredWithholdingRuleAdjuster(double percent) implements TieredWithholdingRuleFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredWithholdingRule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
