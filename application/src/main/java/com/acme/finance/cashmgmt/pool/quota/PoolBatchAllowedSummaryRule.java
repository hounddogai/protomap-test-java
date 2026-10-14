package com.acme.finance.cashmgmt.pool.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PoolBatchAllowedSummaryRule(List<String> allowed) implements PoolBatchRule {
    @Override
    public List<String> check(PoolBatch item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSummary()))) {
            return new ArrayList<>(List.of(String.format("summary %s is inconsistent", item.getSummary())));
        }
        return new ArrayList<>();
    }
}
