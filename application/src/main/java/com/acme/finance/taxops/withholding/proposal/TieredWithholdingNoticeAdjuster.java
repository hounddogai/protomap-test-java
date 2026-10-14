package com.acme.finance.taxops.withholding.proposal;

import java.util.List;

public record TieredWithholdingNoticeAdjuster(
        List<Double> bounds,
        List<Double> rates) implements WithholdingNoticeModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(WithholdingNotice item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
