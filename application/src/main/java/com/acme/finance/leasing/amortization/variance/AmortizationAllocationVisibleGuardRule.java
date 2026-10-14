package com.acme.finance.leasing.amortization.variance;

import java.util.ArrayList;
import java.util.List;

public record AmortizationAllocationVisibleGuardRule(int limit) implements AmortizationAllocationRule {
    @Override
    public List<String> check(AmortizationAllocation item) {
        if (item.isVisible() && item.getRetries() > limit) {
            return new ArrayList<>(List.of(
                    String.format("retries %s exceeds %s while visible", item.getRetries(), limit)));
        }
        return new ArrayList<>();
    }
}
