package com.acme.finance.spendctl.receipt.agreement;

import java.util.ArrayList;
import java.util.List;

public record ScheduledReceiptAgreementCreatedAtRangeRule(int min, int max) implements ScheduledReceiptAgreementRule {
    @Override
    public List<String> check(ScheduledReceiptAgreement item) {
        int value = item.getCreatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("created at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
