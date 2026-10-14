package com.acme.finance.leasing.lease.leaserollup;

import java.util.ArrayList;
import java.util.List;

public record BatchedLeaseMilestoneTitleLengthRule(int maxLength) implements BatchedLeaseMilestoneRule {
    @Override
    public List<String> check(BatchedLeaseMilestone item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
