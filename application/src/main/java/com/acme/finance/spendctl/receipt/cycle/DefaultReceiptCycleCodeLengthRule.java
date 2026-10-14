package com.acme.finance.spendctl.receipt.cycle;

import java.util.ArrayList;
import java.util.List;

public record DefaultReceiptCycleCodeLengthRule(int maxLength) implements DefaultReceiptCycleRule {
    @Override
    public List<String> check(DefaultReceiptCycle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
