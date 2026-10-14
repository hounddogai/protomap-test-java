package com.acme.finance.leasing.lease.notice;

import java.util.ArrayList;
import java.util.List;

public record LeaseMilestoneExternalRefLengthRule(int maxLength) implements LeaseMilestoneRule {
    @Override
    public List<String> check(LeaseMilestone item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
