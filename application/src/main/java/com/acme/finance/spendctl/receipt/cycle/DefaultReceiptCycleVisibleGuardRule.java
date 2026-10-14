package com.acme.finance.spendctl.receipt.cycle;

import java.util.ArrayList;
import java.util.List;

public record DefaultReceiptCycleVisibleGuardRule(int limit) implements DefaultReceiptCycleRule {
    @Override
    public List<String> check(DefaultReceiptCycle item) {
        if (item.isVisible() && item.getQuantity() > limit) {
            return new ArrayList<>(List.of(
                    String.format("quantity %s exceeds %s while visible", item.getQuantity(), limit)));
        }
        return new ArrayList<>();
    }
}
