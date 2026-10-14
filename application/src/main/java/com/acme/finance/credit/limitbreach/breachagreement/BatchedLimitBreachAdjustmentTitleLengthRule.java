package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.ArrayList;
import java.util.List;

public record BatchedLimitBreachAdjustmentTitleLengthRule(int maxLength) implements BatchedLimitBreachAdjustmentRule {
    @Override
    public List<String> check(BatchedLimitBreachAdjustment item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
