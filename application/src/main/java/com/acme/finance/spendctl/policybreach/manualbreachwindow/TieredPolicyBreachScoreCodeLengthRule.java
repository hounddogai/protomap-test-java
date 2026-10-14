package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import java.util.ArrayList;
import java.util.List;

public record TieredPolicyBreachScoreCodeLengthRule(int maxLength) implements TieredPolicyBreachScoreRule {
    @Override
    public List<String> check(TieredPolicyBreachScore item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
