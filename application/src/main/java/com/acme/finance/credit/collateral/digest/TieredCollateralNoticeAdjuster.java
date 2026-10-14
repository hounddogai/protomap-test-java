package com.acme.finance.credit.collateral.digest;

import java.util.List;

public record TieredCollateralNoticeAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CollateralNoticeFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CollateralNotice item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
