package com.acme.finance.credit.creditline.quota;

import java.util.ArrayList;
import java.util.List;

public record ManualCreditLineScoreAmountRangeRule(double min, double max) implements ManualCreditLineScoreRule {
    @Override
    public List<String> check(ManualCreditLineScore item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
