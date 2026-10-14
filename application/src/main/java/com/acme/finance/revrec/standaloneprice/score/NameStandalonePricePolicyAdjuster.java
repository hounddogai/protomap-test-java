package com.acme.finance.revrec.standaloneprice.score;

import java.util.Map;

public record NameStandalonePricePolicyAdjuster(Map<String, Double> factors) implements StandalonePricePolicyModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(StandalonePricePolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
