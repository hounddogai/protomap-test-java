package com.acme.finance.spendctl.receipt.bundle;

import java.util.ArrayList;
import java.util.List;

public record ReceiptMetricCodeLengthRule(int maxLength) implements ReceiptMetricRule {
    @Override
    public List<String> check(ReceiptMetric item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
