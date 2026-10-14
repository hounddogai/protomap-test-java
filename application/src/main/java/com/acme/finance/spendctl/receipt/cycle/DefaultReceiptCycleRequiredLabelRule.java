package com.acme.finance.spendctl.receipt.cycle;

import java.util.ArrayList;
import java.util.List;

public record DefaultReceiptCycleRequiredLabelRule(String message) implements DefaultReceiptCycleRule {
    @Override
    public List<String> check(DefaultReceiptCycle item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
