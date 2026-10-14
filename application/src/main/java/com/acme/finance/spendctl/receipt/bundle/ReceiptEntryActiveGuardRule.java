package com.acme.finance.spendctl.receipt.bundle;

import java.util.ArrayList;
import java.util.List;

public record ReceiptEntryActiveGuardRule(int limit) implements ReceiptEntryRule {
    @Override
    public List<String> check(ReceiptEntry item) {
        if (item.isActive() && item.getBatchSize() > limit) {
            return new ArrayList<>(List.of(
                    String.format("batch size %s exceeds %s while active", item.getBatchSize(), limit)));
        }
        return new ArrayList<>();
    }
}
