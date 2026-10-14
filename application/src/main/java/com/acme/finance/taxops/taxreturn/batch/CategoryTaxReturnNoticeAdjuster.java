package com.acme.finance.taxops.taxreturn.batch;

import java.util.Map;

public record CategoryTaxReturnNoticeAdjuster(Map<String, Double> factors) implements TaxReturnNoticeStep {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(TaxReturnNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
