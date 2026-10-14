package com.acme.finance.spendctl.receipt.review;

import java.util.ArrayList;
import java.util.List;

public record ReceiptDigestEndsAtRangeRule(int min, int max) implements ReceiptDigestRule {
    @Override
    public List<String> check(ReceiptDigest item) {
        int value = item.getEndsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ends at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
