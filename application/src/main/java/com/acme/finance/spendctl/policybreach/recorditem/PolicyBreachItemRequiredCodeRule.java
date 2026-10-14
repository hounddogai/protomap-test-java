package com.acme.finance.spendctl.policybreach.recorditem;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachItemRequiredCodeRule(String message) implements PolicyBreachItemRule {
    @Override
    public List<String> check(PolicyBreachItem item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
