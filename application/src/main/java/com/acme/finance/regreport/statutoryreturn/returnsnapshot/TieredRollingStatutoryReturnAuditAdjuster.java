package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import java.util.List;

public record TieredRollingStatutoryReturnAuditAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RollingStatutoryReturnAuditAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RollingStatutoryReturnAudit item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
