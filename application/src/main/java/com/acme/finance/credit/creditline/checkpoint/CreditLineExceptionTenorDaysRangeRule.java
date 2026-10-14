package com.acme.finance.credit.creditline.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record CreditLineExceptionTenorDaysRangeRule(int min, int max) implements CreditLineExceptionRule {
    @Override
    public List<String> check(CreditLineException item) {
        int value = item.getTenorDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tenor days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
