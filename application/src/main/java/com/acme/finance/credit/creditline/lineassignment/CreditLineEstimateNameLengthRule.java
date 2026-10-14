package com.acme.finance.credit.creditline.lineassignment;

import java.util.ArrayList;
import java.util.List;

public record CreditLineEstimateNameLengthRule(int maxLength) implements CreditLineEstimateRule {
    @Override
    public List<String> check(CreditLineEstimate item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
