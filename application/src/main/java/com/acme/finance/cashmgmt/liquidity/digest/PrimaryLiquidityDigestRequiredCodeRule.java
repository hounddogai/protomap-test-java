package com.acme.finance.cashmgmt.liquidity.digest;

import java.util.ArrayList;
import java.util.List;

public record PrimaryLiquidityDigestRequiredCodeRule(String message) implements PrimaryLiquidityDigestRule {
    @Override
    public List<String> check(PrimaryLiquidityDigest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
