package com.acme.finance.leasing.lease.baseline;

import java.util.ArrayList;
import java.util.List;

public record GlobalLeaseMilestoneCodeLengthRule(int maxLength) implements GlobalLeaseMilestoneRule {
    @Override
    public List<String> check(GlobalLeaseMilestone item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
