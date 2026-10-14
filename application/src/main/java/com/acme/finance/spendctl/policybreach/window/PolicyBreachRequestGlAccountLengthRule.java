package com.acme.finance.spendctl.policybreach.window;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachRequestGlAccountLengthRule(int maxLength) implements PolicyBreachRequestRule {
    @Override
    public List<String> check(PolicyBreachRequest item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
