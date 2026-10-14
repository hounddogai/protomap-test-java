package com.acme.finance.taxops.withholding.checkpoint;

import java.util.List;

public record TieredWithholdingScheduleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements WithholdingScheduleModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(WithholdingSchedule item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
