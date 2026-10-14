package com.acme.finance.revrec.standaloneprice.estimate;

import java.util.Map;

public record RegionDefaultStandalonePriceProposalAdjuster(
        Map<String, Double> factors) implements DefaultStandalonePriceProposalAdjuster {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(DefaultStandalonePriceProposal item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
