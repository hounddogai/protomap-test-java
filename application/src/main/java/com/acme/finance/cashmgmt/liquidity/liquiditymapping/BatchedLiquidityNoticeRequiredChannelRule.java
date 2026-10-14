package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import java.util.ArrayList;
import java.util.List;

public record BatchedLiquidityNoticeRequiredChannelRule(String message) implements BatchedLiquidityNoticeRule {
    @Override
    public List<String> check(BatchedLiquidityNotice item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
