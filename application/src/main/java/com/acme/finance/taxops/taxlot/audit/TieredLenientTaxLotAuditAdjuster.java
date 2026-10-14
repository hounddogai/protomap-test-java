package com.acme.finance.taxops.taxlot.audit;

import java.util.List;

public record TieredLenientTaxLotAuditAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LenientTaxLotAuditAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LenientTaxLotAudit item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
