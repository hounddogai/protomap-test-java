package com.acme.finance.closeops.accrual.policy;

import java.util.ArrayList;
import java.util.List;

public record AccrualMappingActiveGuardRule(double limit) implements AccrualMappingRule {
    @Override
    public List<String> check(AccrualMapping item) {
        if (item.isActive() && item.getThreshold() > limit) {
            return new ArrayList<>(List.of(
                    String.format("threshold %s exceeds %s while active", item.getThreshold(), limit)));
        }
        return new ArrayList<>();
    }
}
