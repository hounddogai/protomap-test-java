package com.acme.finance.leasing.remeasurement.template;

import java.util.Map;

public record LocaleManualRemeasurementLedgerAdjuster(
        Map<String, Double> factors) implements ManualRemeasurementLedgerFactor {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(ManualRemeasurementLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
