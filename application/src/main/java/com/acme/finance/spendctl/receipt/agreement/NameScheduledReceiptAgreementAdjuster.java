package com.acme.finance.spendctl.receipt.agreement;

import java.util.Map;

public record NameScheduledReceiptAgreementAdjuster(
        Map<String, Double> factors) implements ScheduledReceiptAgreementAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(ScheduledReceiptAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
