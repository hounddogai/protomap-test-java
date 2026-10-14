package com.acme.finance.spendctl.receipt.baseline;

import java.util.ArrayList;
import java.util.List;

public record ReceiptBaselineValueDateRangeRule(int min, int max) implements ReceiptBaselineRule {
    @Override
    public List<String> check(ReceiptBaseline item) {
        int value = item.getValueDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("value date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
