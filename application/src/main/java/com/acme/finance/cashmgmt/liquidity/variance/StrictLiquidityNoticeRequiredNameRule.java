package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.ArrayList;
import java.util.List;

public record StrictLiquidityNoticeRequiredNameRule(String message) implements StrictLiquidityNoticeRule {
    @Override
    public List<String> check(StrictLiquidityNotice item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
