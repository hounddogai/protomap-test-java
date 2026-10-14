package com.acme.finance.spendctl.purchasecard.milestone;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPurchaseCardCheckpointContactEmailLengthRule(
        int maxLength) implements SeasonalPurchaseCardCheckpointRule {
    @Override
    public List<String> check(SeasonalPurchaseCardCheckpoint item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
