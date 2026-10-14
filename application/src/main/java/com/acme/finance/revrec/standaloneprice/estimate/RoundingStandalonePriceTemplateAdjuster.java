package com.acme.finance.revrec.standaloneprice.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStandalonePriceTemplateAdjuster(double step) implements StandalonePriceTemplateModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StandalonePriceTemplate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
