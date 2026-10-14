package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import java.util.ArrayList;
import java.util.List;

public record BatchedLiquidityNoticePinnedGuardRule(double limit) implements BatchedLiquidityNoticeRule {
    @Override
    public List<String> check(BatchedLiquidityNotice item) {
        if (item.isPinned() && item.getPrincipal() > limit) {
            return new ArrayList<>(List.of(
                    String.format("principal %s exceeds %s while pinned", item.getPrincipal(), limit)));
        }
        return new ArrayList<>();
    }
}
