package com.acme.finance.taxops.taxlot.profile;

import java.util.List;

public record TieredTaxLotReservationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements TaxLotReservationAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TaxLotReservation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
