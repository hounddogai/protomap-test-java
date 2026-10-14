package com.acme.finance.cashmgmt.liquidity.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CappedLiquidityDigestAllowedSummaryRule(List<String> allowed) implements CappedLiquidityDigestRule {
    @Override
    public List<String> check(CappedLiquidityDigest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSummary()))) {
            return new ArrayList<>(List.of(String.format("summary %s is duplicated", item.getSummary())));
        }
        return new ArrayList<>();
    }
}
