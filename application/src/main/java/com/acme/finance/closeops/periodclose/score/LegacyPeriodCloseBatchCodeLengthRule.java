package com.acme.finance.closeops.periodclose.score;

import java.util.ArrayList;
import java.util.List;

public record LegacyPeriodCloseBatchCodeLengthRule(int maxLength) implements LegacyPeriodCloseBatchRule {
    @Override
    public List<String> check(LegacyPeriodCloseBatch item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
