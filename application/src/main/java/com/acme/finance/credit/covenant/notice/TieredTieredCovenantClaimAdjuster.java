package com.acme.finance.credit.covenant.notice;

import java.util.List;

public record TieredTieredCovenantClaimAdjuster(
        List<Double> bounds,
        List<Double> rates) implements TieredCovenantClaimAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TieredCovenantClaim item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
