package com.acme.finance.cashmgmt.liquidity.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LiquidityEntryAllowedCodeRule(List<String> allowed) implements LiquidityEntryRule {
    @Override
    public List<String> check(LiquidityEntry item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is unknown", item.getCode())));
        }
        return new ArrayList<>();
    }
}
