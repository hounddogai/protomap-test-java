package com.acme.finance.leasing.lease.plan;

import java.util.ArrayList;
import java.util.List;

public record TieredLeaseScoreSummaryLengthRule(int maxLength) implements TieredLeaseScoreRule {
    @Override
    public List<String> check(TieredLeaseScore item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
