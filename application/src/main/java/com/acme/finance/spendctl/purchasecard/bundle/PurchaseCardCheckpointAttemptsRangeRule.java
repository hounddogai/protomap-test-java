package com.acme.finance.spendctl.purchasecard.bundle;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardCheckpointAttemptsRangeRule(int min, int max) implements PurchaseCardCheckpointRule {
    @Override
    public List<String> check(PurchaseCardCheckpoint item) {
        int value = item.getAttempts();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("attempts %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("attempts %s is above %s", value, max));
        }
        return problems;
    }
}
