package com.acme.finance.spendctl.spendlimit.claim;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitDraftWeightRangeRule(double min, double max) implements SpendLimitDraftRule {
    @Override
    public List<String> check(SpendLimitDraft item) {
        double value = item.getWeight();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("weight %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
