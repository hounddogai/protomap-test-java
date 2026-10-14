package com.acme.finance.cashmgmt.liquidity.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PrimaryLiquidityDigestAllowedTimezoneRule(List<String> allowed) implements PrimaryLiquidityDigestRule {
    @Override
    public List<String> check(PrimaryLiquidityDigest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTimezone()))) {
            return new ArrayList<>(List.of(String.format("timezone %s is above maximum", item.getTimezone())));
        }
        return new ArrayList<>();
    }
}
