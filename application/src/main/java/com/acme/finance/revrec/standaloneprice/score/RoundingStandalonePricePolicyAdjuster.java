package com.acme.finance.revrec.standaloneprice.score;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStandalonePricePolicyAdjuster(double step) implements StandalonePricePolicyModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StandalonePricePolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}
