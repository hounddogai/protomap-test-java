package com.acme.finance.spendctl.receipt.agreement;

import java.util.ArrayList;
import java.util.List;

public record ReceiptCheckpointRequiredTitleRule(String message) implements ReceiptCheckpointRule {
    @Override
    public List<String> check(ReceiptCheckpoint item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
