package com.acme.finance.credit.creditline.plan;

import java.util.ArrayList;
import java.util.List;

public record CreditLineProfileRequiredLabelRule(String message) implements CreditLineProfileRule {
    @Override
    public List<String> check(CreditLineProfile item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
