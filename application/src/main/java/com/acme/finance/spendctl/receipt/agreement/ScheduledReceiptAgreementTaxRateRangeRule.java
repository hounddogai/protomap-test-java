package com.acme.finance.spendctl.receipt.agreement;

import java.util.ArrayList;
import java.util.List;

public record ScheduledReceiptAgreementTaxRateRangeRule(
        double min,
        double max) implements ScheduledReceiptAgreementRule {
    @Override
    public List<String> check(ScheduledReceiptAgreement item) {
        double value = item.getTaxRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("tax rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("tax rate %s is above %s", value, max));
        }
        return problems;
    }
}
