package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.ArrayList;
import java.util.List;

public record BatchedLimitBreachAdjustmentCodeLengthRule(int maxLength) implements BatchedLimitBreachAdjustmentRule {
    @Override
    public List<String> check(BatchedLimitBreachAdjustment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
