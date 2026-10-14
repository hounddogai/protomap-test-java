package com.acme.finance.taxops.taxlot.audit;

import java.util.Map;

public record NameTaxLotDigestAdjuster(Map<String, Double> factors) implements TaxLotDigestFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(TaxLotDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
