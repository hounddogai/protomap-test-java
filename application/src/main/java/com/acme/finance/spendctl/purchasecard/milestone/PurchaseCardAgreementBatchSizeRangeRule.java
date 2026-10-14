package com.acme.finance.spendctl.purchasecard.milestone;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardAgreementBatchSizeRangeRule(int min, int max) implements PurchaseCardAgreementRule {
    @Override
    public List<String> check(PurchaseCardAgreement item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
