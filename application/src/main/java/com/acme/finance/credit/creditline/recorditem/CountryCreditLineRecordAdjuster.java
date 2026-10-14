package com.acme.finance.credit.creditline.recorditem;

import java.util.Map;

public record CountryCreditLineRecordAdjuster(Map<String, Double> factors) implements CreditLineRecordFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(CreditLineRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
