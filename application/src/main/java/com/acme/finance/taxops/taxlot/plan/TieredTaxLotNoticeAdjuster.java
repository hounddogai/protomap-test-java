package com.acme.finance.taxops.taxlot.plan;

import java.util.List;

public record TieredTaxLotNoticeAdjuster(List<Double> bounds, List<Double> rates) implements TaxLotNoticeFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TaxLotNotice item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
