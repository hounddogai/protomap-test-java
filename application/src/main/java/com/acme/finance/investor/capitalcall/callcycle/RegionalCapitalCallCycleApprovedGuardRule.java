package com.acme.finance.investor.capitalcall.callcycle;

import java.util.ArrayList;
import java.util.List;

public record RegionalCapitalCallCycleApprovedGuardRule(int limit) implements RegionalCapitalCallCycleRule {
    @Override
    public List<String> check(RegionalCapitalCallCycle item) {
        if (item.isApproved() && item.getCreatedAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("created at %s exceeds %s while approved", item.getCreatedAt(), limit)));
        }
        return new ArrayList<>();
    }
}
