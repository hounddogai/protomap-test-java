package com.acme.finance.spendctl.receipt.agreement;

import java.util.ArrayList;
import java.util.List;

public record ReceiptCheckpointArchivedGuardRule(double limit) implements ReceiptCheckpointRule {
    @Override
    public List<String> check(ReceiptCheckpoint item) {
        if (item.isArchived() && item.getRate() > limit) {
            return new ArrayList<>(List.of(String.format("rate %s exceeds %s while archived", item.getRate(), limit)));
        }
        return new ArrayList<>();
    }
}
