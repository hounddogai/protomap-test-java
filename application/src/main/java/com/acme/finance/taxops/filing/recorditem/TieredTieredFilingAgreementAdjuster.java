package com.acme.finance.taxops.filing.recorditem;

import java.util.List;

public record TieredTieredFilingAgreementAdjuster(
        List<Double> bounds,
        List<Double> rates) implements TieredFilingAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TieredFilingAgreement item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
