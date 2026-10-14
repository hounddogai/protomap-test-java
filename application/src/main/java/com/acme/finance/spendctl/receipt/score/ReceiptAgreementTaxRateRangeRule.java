package com.acme.finance.spendctl.receipt.score;

import java.util.ArrayList;
import java.util.List;

public record ReceiptAgreementTaxRateRangeRule(double min, double max) implements ReceiptAgreementRule {
    @Override
    public List<String> check(ReceiptAgreement item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
