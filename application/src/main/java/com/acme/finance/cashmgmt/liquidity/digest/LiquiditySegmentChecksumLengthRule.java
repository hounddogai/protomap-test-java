package com.acme.finance.cashmgmt.liquidity.digest;

import java.util.ArrayList;
import java.util.List;

public record LiquiditySegmentChecksumLengthRule(int maxLength) implements LiquiditySegmentRule {
    @Override
    public List<String> check(LiquiditySegment item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
