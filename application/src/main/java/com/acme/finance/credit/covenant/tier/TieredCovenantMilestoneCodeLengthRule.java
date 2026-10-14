package com.acme.finance.credit.covenant.tier;

import java.util.ArrayList;
import java.util.List;

public record TieredCovenantMilestoneCodeLengthRule(int maxLength) implements TieredCovenantMilestoneRule {
    @Override
    public List<String> check(TieredCovenantMilestone item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
