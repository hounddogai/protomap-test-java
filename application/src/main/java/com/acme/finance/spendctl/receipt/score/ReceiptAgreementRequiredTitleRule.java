package com.acme.finance.spendctl.receipt.score;

import java.util.ArrayList;
import java.util.List;

public record ReceiptAgreementRequiredTitleRule(String message) implements ReceiptAgreementRule {
    @Override
    public List<String> check(ReceiptAgreement item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
