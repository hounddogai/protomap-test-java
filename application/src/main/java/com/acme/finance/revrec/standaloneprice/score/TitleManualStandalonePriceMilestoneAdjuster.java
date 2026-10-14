package com.acme.finance.revrec.standaloneprice.score;

import java.util.Map;

public record TitleManualStandalonePriceMilestoneAdjuster(
        Map<String, Double> factors) implements ManualStandalonePriceMilestoneFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ManualStandalonePriceMilestone item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
