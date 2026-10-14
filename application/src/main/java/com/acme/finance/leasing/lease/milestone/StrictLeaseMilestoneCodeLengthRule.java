package com.acme.finance.leasing.lease.milestone;

import java.util.ArrayList;
import java.util.List;

public record StrictLeaseMilestoneCodeLengthRule(int maxLength) implements StrictLeaseMilestoneRule {
    @Override
    public List<String> check(StrictLeaseMilestone item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
