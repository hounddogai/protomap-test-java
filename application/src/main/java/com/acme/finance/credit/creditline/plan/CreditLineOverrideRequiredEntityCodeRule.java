package com.acme.finance.credit.creditline.plan;

import java.util.ArrayList;
import java.util.List;

public record CreditLineOverrideRequiredEntityCodeRule(String message) implements CreditLineOverrideRule {
    @Override
    public List<String> check(CreditLineOverride item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
