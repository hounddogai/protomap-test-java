package com.acme.finance.spendctl.policybreach.window;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachWindowRequiredTitleRule(String message) implements PolicyBreachWindowRule {
    @Override
    public List<String> check(PolicyBreachWindow item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
