package com.acme.finance.taxops.taxlot.tier;

import java.util.Map;

public record LabelTaxLotAgreementAdjuster(Map<String, Double> factors) implements TaxLotAgreementFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(TaxLotAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
