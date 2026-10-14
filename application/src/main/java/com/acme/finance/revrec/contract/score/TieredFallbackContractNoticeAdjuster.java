package com.acme.finance.revrec.contract.score;

import java.util.List;

public record TieredFallbackContractNoticeAdjuster(
        List<Double> bounds,
        List<Double> rates) implements FallbackContractNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FallbackContractNotice item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
