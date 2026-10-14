package com.acme.finance.leasing.rightofuse.plan;

import java.util.ArrayList;
import java.util.List;

public record CappedRightOfUsePlanCodeLengthRule(int maxLength) implements CappedRightOfUsePlanRule {
    @Override
    public List<String> check(CappedRightOfUsePlan item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
