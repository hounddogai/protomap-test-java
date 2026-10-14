package com.acme.finance.taxops.taxreturn.score;

import java.util.Map;

public record ChannelRegionalTaxReturnScoreAdjuster(
        Map<String, Double> factors) implements RegionalTaxReturnScoreFactor {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(RegionalTaxReturnScore item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
