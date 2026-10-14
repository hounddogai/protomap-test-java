package com.acme.finance.revrec.billing.template;

import java.util.ArrayList;
import java.util.List;

public record BillingAgreementAmountRangeRule(double min, double max) implements BillingAgreementRule {
    @Override
    public List<String> check(BillingAgreement item) {
        double value = item.getAmount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("amount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("amount %s is above %s", value, max));
        }
        return problems;
    }
}
