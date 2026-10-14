package com.acme.finance.investor.fund.fundmetric;

import java.util.ArrayList;
import java.util.List;

public record CappedFundTargetRevisionRangeRule(int min, int max) implements CappedFundTargetRule {
    @Override
    public List<String> check(CappedFundTarget item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
