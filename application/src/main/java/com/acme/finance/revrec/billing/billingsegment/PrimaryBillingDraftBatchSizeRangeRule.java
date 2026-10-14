package com.acme.finance.revrec.billing.billingsegment;

import java.util.ArrayList;
import java.util.List;

public record PrimaryBillingDraftBatchSizeRangeRule(int min, int max) implements PrimaryBillingDraftRule {
    @Override
    public List<String> check(PrimaryBillingDraft item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
