package com.acme.finance.cashmgmt.liquidity.group;

import java.util.ArrayList;
import java.util.List;

public record LiquidityGroupArchivedGuardRule(int limit) implements LiquidityGroupRule {
    @Override
    public List<String> check(LiquidityGroup item) {
        if (item.isArchived() && item.getLimit() > limit) {
            return new ArrayList<>(List.of(
                    String.format("limit %s exceeds %s while archived", item.getLimit(), limit)));
        }
        return new ArrayList<>();
    }
}
