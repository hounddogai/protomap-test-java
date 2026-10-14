package com.acme.finance.spendctl.receipt.bundle;

import java.util.ArrayList;
import java.util.List;

public record ReceiptEntryRateRangeRule(double min, double max) implements ReceiptEntryRule {
    @Override
    public List<String> check(ReceiptEntry item) {
        double value = item.getRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
