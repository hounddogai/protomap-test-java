package com.acme.finance.credit.creditline.plan;

import java.util.ArrayList;
import java.util.List;

public record CreditLineOverrideEntityCodeLengthRule(int maxLength) implements CreditLineOverrideRule {
    @Override
    public List<String> check(CreditLineOverride item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
