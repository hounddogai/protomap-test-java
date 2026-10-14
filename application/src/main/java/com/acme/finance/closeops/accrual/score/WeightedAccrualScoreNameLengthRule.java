package com.acme.finance.closeops.accrual.score;

import java.util.ArrayList;
import java.util.List;

public record WeightedAccrualScoreNameLengthRule(int maxLength) implements WeightedAccrualScoreRule {
    @Override
    public List<String> check(WeightedAccrualScore item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
