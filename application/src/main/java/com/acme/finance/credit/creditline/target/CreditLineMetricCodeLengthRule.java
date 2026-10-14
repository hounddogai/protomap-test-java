package com.acme.finance.credit.creditline.target;

import java.util.ArrayList;
import java.util.List;

public record CreditLineMetricCodeLengthRule(int maxLength) implements CreditLineMetricRule {
    @Override
    public List<String> check(CreditLineMetric item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
