package com.acme.finance.leasing.rightofuse.useplan;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveRightOfUsePlanNameLengthRule(int maxLength) implements AdaptiveRightOfUsePlanRule {
    @Override
    public List<String> check(AdaptiveRightOfUsePlan item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
