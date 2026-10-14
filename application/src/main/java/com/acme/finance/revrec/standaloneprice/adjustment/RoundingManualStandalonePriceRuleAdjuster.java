package com.acme.finance.revrec.standaloneprice.adjustment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualStandalonePriceRuleAdjuster(double step) implements ManualStandalonePriceRuleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualStandalonePriceRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
