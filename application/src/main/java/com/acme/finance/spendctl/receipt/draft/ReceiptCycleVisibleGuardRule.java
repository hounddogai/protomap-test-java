package com.acme.finance.spendctl.receipt.draft;

import java.util.ArrayList;
import java.util.List;

public record ReceiptCycleVisibleGuardRule(double limit) implements ReceiptCycleRule {
    @Override
    public List<String> check(ReceiptCycle item) {
        if (item.isVisible() && item.getCeiling() > limit) {
            return new ArrayList<>(List.of(
                    String.format("ceiling %s exceeds %s while visible", item.getCeiling(), limit)));
        }
        return new ArrayList<>();
    }
}
