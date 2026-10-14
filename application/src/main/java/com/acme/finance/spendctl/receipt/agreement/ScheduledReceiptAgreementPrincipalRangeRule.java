package com.acme.finance.spendctl.receipt.agreement;

import java.util.ArrayList;
import java.util.List;

public record ScheduledReceiptAgreementPrincipalRangeRule(
        double min,
        double max) implements ScheduledReceiptAgreementRule {
    @Override
    public List<String> check(ScheduledReceiptAgreement item) {
        double value = item.getPrincipal();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("principal %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("principal %s is above %s", value, max));
        }
        return problems;
    }
}
