package com.acme.finance.leasing.rightofuse.metric;

import java.util.List;

public record TieredRightOfUseAgreementAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RightOfUseAgreementModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RightOfUseAgreement item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
