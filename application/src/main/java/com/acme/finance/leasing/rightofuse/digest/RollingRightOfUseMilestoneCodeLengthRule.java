package com.acme.finance.leasing.rightofuse.digest;

import java.util.ArrayList;
import java.util.List;

public record RollingRightOfUseMilestoneCodeLengthRule(int maxLength) implements RollingRightOfUseMilestoneRule {
    @Override
    public List<String> check(RollingRightOfUseMilestone item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
