package com.acme.finance.spendctl.policybreach.window;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachWindowRequiredChecksumRule(String message) implements PolicyBreachWindowRule {
    @Override
    public List<String> check(PolicyBreachWindow item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
