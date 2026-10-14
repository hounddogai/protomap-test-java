package com.acme.finance.spendctl.receipt.bundle;

import java.util.ArrayList;
import java.util.List;

public record ReceiptMetricPinnedGuardRule(int limit) implements ReceiptMetricRule {
    @Override
    public List<String> check(ReceiptMetric item) {
        if (item.isPinned() && item.getRetries() > limit) {
            return new ArrayList<>(List.of(
                    String.format("retries %s exceeds %s while pinned", item.getRetries(), limit)));
        }
        return new ArrayList<>();
    }
}
