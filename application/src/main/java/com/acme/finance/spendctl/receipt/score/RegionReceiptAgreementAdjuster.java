package com.acme.finance.spendctl.receipt.score;

import java.util.Map;

public record RegionReceiptAgreementAdjuster(Map<String, Double> factors) implements ReceiptAgreementFactor {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(ReceiptAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
