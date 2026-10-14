package com.acme.finance.leasing.rightofuse.proposal;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseRuleUnitLengthRule(int maxLength) implements RightOfUseRuleRule {
    @Override
    public List<String> check(RightOfUseRule item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
