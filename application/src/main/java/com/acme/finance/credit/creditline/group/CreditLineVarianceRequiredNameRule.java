package com.acme.finance.credit.creditline.group;

import java.util.ArrayList;
import java.util.List;

public record CreditLineVarianceRequiredNameRule(String message) implements CreditLineVarianceRule {
    @Override
    public List<String> check(CreditLineVariance item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
