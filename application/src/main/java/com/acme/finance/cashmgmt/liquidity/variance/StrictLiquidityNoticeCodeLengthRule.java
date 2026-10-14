package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.ArrayList;
import java.util.List;

public record StrictLiquidityNoticeCodeLengthRule(int maxLength) implements StrictLiquidityNoticeRule {
    @Override
    public List<String> check(StrictLiquidityNotice item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
