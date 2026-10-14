package com.acme.finance.spendctl.receipt.agreement;

import java.util.ArrayList;
import java.util.List;

public record ScheduledReceiptAgreementRequiredCodeRule(String message) implements ScheduledReceiptAgreementRule {
    @Override
    public List<String> check(ScheduledReceiptAgreement item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
