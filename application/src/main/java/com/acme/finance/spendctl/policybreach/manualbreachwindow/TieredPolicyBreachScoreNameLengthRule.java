package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import java.util.ArrayList;
import java.util.List;

public record TieredPolicyBreachScoreNameLengthRule(int maxLength) implements TieredPolicyBreachScoreRule {
    @Override
    public List<String> check(TieredPolicyBreachScore item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
