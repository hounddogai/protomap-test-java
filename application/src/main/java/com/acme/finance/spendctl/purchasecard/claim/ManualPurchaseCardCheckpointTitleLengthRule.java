package com.acme.finance.spendctl.purchasecard.claim;

import java.util.ArrayList;
import java.util.List;

public record ManualPurchaseCardCheckpointTitleLengthRule(int maxLength) implements ManualPurchaseCardCheckpointRule {
    @Override
    public List<String> check(ManualPurchaseCardCheckpoint item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
