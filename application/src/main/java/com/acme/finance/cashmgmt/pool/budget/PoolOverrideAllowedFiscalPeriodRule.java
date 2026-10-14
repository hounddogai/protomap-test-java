package com.acme.finance.cashmgmt.pool.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PoolOverrideAllowedFiscalPeriodRule(List<String> allowed) implements PoolOverrideRule {
    @Override
    public List<String> check(PoolOverride item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getFiscalPeriod()))) {
            return new ArrayList<>(List.of(String.format("fiscal period %s is stale", item.getFiscalPeriod())));
        }
        return new ArrayList<>();
    }
}
