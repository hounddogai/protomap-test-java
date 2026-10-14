package com.acme.finance.investor.commitment.allocation;

import java.util.ArrayList;
import java.util.List;

public record CommitmentAllocationVisibleGuardRule(double limit) implements CommitmentAllocationRule {
    @Override
    public List<String> check(CommitmentAllocation item) {
        if (item.isVisible() && item.getTaxRate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("tax rate %s exceeds %s while visible", item.getTaxRate(), limit)));
        }
        return new ArrayList<>();
    }
}
