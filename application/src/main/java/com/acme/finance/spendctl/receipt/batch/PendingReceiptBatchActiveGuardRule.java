package com.acme.finance.spendctl.receipt.batch;

import java.util.ArrayList;
import java.util.List;

public record PendingReceiptBatchActiveGuardRule(int limit) implements PendingReceiptBatchRule {
    @Override
    public List<String> check(PendingReceiptBatch item) {
        if (item.isActive() && item.getUpdatedAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("updated at %s exceeds %s while active", item.getUpdatedAt(), limit)));
        }
        return new ArrayList<>();
    }
}
