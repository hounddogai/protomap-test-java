package com.acme.finance.spendctl.receipt.receiptagreement;

import java.util.Map;

public record LocaleManualReceiptAgreementAdjuster(Map<String, Double> factors) implements ManualReceiptAgreementStep {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(ManualReceiptAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
