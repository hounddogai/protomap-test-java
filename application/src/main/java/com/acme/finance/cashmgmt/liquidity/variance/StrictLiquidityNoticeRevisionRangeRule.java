package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.ArrayList;
import java.util.List;

public record StrictLiquidityNoticeRevisionRangeRule(int min, int max) implements StrictLiquidityNoticeRule {
    @Override
    public List<String> check(StrictLiquidityNotice item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
