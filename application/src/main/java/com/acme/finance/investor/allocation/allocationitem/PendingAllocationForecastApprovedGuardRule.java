package com.acme.finance.investor.allocation.allocationitem;

import java.util.ArrayList;
import java.util.List;

public record PendingAllocationForecastApprovedGuardRule(double limit) implements PendingAllocationForecastRule {
    @Override
    public List<String> check(PendingAllocationForecast item) {
        if (item.isApproved() && item.getRate() > limit) {
            return new ArrayList<>(List.of(String.format("rate %s exceeds %s while approved", item.getRate(), limit)));
        }
        return new ArrayList<>();
    }
}
