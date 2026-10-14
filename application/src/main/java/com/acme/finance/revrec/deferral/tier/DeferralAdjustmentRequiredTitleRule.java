package com.acme.finance.revrec.deferral.tier;

import java.util.ArrayList;
import java.util.List;

public record DeferralAdjustmentRequiredTitleRule(String message) implements DeferralAdjustmentRule {
    @Override
    public List<String> check(DeferralAdjustment item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
