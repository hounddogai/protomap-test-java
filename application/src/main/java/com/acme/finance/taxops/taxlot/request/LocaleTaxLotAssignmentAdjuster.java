package com.acme.finance.taxops.taxlot.request;

import java.util.Map;

public record LocaleTaxLotAssignmentAdjuster(Map<String, Double> factors) implements TaxLotAssignmentModifier {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(TaxLotAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
