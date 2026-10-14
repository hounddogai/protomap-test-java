package com.acme.finance.spendctl.purchasecard.milestone;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardAgreementDurationMinutesRangeRule(int min, int max) implements PurchaseCardAgreementRule {
    @Override
    public List<String> check(PurchaseCardAgreement item) {
        int value = item.getDurationMinutes();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("duration minutes %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("duration minutes %s is above %s", value, max));
        }
        return problems;
    }
}
