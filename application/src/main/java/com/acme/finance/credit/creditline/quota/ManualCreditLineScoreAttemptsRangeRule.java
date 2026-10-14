package com.acme.finance.credit.creditline.quota;

import java.util.ArrayList;
import java.util.List;

public record ManualCreditLineScoreAttemptsRangeRule(int min, int max) implements ManualCreditLineScoreRule {
    @Override
    public List<String> check(ManualCreditLineScore item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
