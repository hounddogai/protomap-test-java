package com.acme.finance.cashmgmt.pool.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalPoolTierAllowedCounterpartyRule(List<String> allowed) implements GlobalPoolTierRule {
    @Override
    public List<String> check(GlobalPoolTier item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCounterparty()))) {
            return new ArrayList<>(List.of(String.format("counterparty %s is out of range", item.getCounterparty())));
        }
        return new ArrayList<>();
    }
}
