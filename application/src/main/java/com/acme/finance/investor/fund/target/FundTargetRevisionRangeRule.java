package com.acme.finance.investor.fund.target;

import java.util.ArrayList;
import java.util.List;

public record FundTargetRevisionRangeRule(int min, int max) implements FundTargetRule {
    @Override
    public List<String> check(FundTarget item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
