package com.acme.finance.investor.fund.proposal;

import java.util.ArrayList;
import java.util.List;

public record RollingFundTierRevisionRangeRule(int min, int max) implements RollingFundTierRule {
    @Override
    public List<String> check(RollingFundTier item) {
        int value = item.getRevision();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("revision %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("revision %s is above %s", value, max));
        }
        return problems;
    }
}
