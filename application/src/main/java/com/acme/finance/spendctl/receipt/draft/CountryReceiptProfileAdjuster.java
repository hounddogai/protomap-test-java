package com.acme.finance.spendctl.receipt.draft;

import java.util.Map;

public record CountryReceiptProfileAdjuster(Map<String, Double> factors) implements ReceiptProfileFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(ReceiptProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
