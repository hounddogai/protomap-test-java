package com.acme.finance.spendctl.purchasecard.bundle;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardCheckpointReviewerLengthRule(int maxLength) implements PurchaseCardCheckpointRule {
    @Override
    public List<String> check(PurchaseCardCheckpoint item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
