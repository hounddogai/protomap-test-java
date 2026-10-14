package com.acme.finance.investor.fund.proposal;

import java.util.ArrayList;
import java.util.List;

public record RollingFundWindowActiveGuardRule(int limit) implements RollingFundWindowRule {
    @Override
    public List<String> check(RollingFundWindow item) {
        if (item.isActive() && item.getQuantity() > limit) {
            return new ArrayList<>(List.of(
                    String.format("quantity %s exceeds %s while active", item.getQuantity(), limit)));
        }
        return new ArrayList<>();
    }
}
