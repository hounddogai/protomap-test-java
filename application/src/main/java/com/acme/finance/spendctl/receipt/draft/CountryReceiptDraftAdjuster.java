package com.acme.finance.spendctl.receipt.draft;

import java.util.Map;

public record CountryReceiptDraftAdjuster(Map<String, Double> factors) implements ReceiptDraftModifier {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(ReceiptDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
