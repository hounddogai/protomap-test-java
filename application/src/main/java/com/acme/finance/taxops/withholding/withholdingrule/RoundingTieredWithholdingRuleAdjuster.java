package com.acme.finance.taxops.withholding.withholdingrule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredWithholdingRuleAdjuster(double step) implements TieredWithholdingRuleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredWithholdingRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
