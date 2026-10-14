package com.acme.finance.revrec.deferral.proposal;

import java.util.ArrayList;
import java.util.List;

public record DeferralGroupGraceDaysRangeRule(int min, int max) implements DeferralGroupRule {
    @Override
    public List<String> check(DeferralGroup item) {
        int value = item.getGraceDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("grace days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
