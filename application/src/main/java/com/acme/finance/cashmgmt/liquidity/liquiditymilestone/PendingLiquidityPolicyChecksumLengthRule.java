package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import java.util.ArrayList;
import java.util.List;

public record PendingLiquidityPolicyChecksumLengthRule(int maxLength) implements PendingLiquidityPolicyRule {
    @Override
    public List<String> check(PendingLiquidityPolicy item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
