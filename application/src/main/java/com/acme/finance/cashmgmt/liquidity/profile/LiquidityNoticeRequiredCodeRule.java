package com.acme.finance.cashmgmt.liquidity.profile;

import java.util.ArrayList;
import java.util.List;

public record LiquidityNoticeRequiredCodeRule(String message) implements LiquidityNoticeRule {
    @Override
    public List<String> check(LiquidityNotice item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
