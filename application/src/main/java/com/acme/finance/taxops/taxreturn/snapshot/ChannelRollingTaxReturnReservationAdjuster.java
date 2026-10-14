package com.acme.finance.taxops.taxreturn.snapshot;

import java.util.Map;

public record ChannelRollingTaxReturnReservationAdjuster(
        Map<String, Double> factors) implements RollingTaxReturnReservationAdjuster {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(RollingTaxReturnReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
