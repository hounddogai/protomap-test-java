package com.acme.finance.credit.creditline.target;

import java.util.ArrayList;
import java.util.List;

public record WeightedCreditLineTargetLabelLengthRule(int maxLength) implements WeightedCreditLineTargetRule {
    @Override
    public List<String> check(WeightedCreditLineTarget item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
