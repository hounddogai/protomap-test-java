package com.acme.finance.spendctl.policybreach.window;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachWindowOwnerIdLengthRule(int maxLength) implements PolicyBreachWindowRule {
    @Override
    public List<String> check(PolicyBreachWindow item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
