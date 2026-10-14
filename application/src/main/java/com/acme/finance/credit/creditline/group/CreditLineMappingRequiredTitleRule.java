package com.acme.finance.credit.creditline.group;

import java.util.ArrayList;
import java.util.List;

public record CreditLineMappingRequiredTitleRule(String message) implements CreditLineMappingRule {
    @Override
    public List<String> check(CreditLineMapping item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
