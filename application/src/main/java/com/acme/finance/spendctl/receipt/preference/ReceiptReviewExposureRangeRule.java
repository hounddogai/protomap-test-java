package com.acme.finance.spendctl.receipt.preference;

import java.util.ArrayList;
import java.util.List;

public record ReceiptReviewExposureRangeRule(double min, double max) implements ReceiptReviewRule {
    @Override
    public List<String> check(ReceiptReview item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
