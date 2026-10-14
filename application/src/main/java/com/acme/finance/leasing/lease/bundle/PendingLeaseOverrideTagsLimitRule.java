package com.acme.finance.leasing.lease.bundle;

import java.util.ArrayList;
import java.util.List;

public record PendingLeaseOverrideTagsLimitRule(int maxCount, List<String> banned) implements PendingLeaseOverrideRule {
    @Override
    public List<String> check(PendingLeaseOverride item) {
        List<String> problems = new ArrayList<>();
        if (item.getTags().size() > maxCount) {
            problems.add(String.format("has %s tags, at most %s allowed", item.getTags().size(), maxCount));
        }
        for (String tag : item.getTags()) {
            if (banned.contains(tag)) {
                problems.add(String.format("tag %s is not allowed", tag));
            }
        }
        return problems;
    }
}
