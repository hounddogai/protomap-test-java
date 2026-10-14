package com.acme.finance.spendctl.receipt.notice;

import java.util.ArrayList;
import java.util.List;

public record ReceiptVarianceRequiredLabelRule(String message) implements ReceiptVarianceRule {
    @Override
    public List<String> check(ReceiptVariance item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
