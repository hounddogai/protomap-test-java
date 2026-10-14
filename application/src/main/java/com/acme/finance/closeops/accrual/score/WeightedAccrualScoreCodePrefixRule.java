package com.acme.finance.closeops.accrual.score;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WeightedAccrualScoreCodePrefixRule(String prefix) implements WeightedAccrualScoreRule {
    @Override
    public List<String> check(WeightedAccrualScore item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
