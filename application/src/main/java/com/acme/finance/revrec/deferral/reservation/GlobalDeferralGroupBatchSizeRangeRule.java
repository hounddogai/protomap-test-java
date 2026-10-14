package com.acme.finance.revrec.deferral.reservation;

import java.util.ArrayList;
import java.util.List;

public record GlobalDeferralGroupBatchSizeRangeRule(int min, int max) implements GlobalDeferralGroupRule {
    @Override
    public List<String> check(GlobalDeferralGroup item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
