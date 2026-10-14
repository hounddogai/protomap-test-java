package com.acme.finance.leasing.renewal.policy;

import java.util.ArrayList;
import java.util.List;

public record RollingRenewalMilestoneCodeLengthRule(int maxLength) implements RollingRenewalMilestoneRule {
    @Override
    public List<String> check(RollingRenewalMilestone item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
