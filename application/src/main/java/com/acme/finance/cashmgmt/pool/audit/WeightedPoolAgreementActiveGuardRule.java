package com.acme.finance.cashmgmt.pool.audit;

import java.util.ArrayList;
import java.util.List;

public record WeightedPoolAgreementActiveGuardRule(int limit) implements WeightedPoolAgreementRule {
    @Override
    public List<String> check(WeightedPoolAgreement item) {
        if (item.isActive() && item.getWindowDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("window days %s exceeds %s while active", item.getWindowDays(), limit)));
        }
        return new ArrayList<>();
    }
}
