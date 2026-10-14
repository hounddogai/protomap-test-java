package com.acme.finance.cashmgmt.sweep.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SweepBatchAllowedSourceRule(List<String> allowed) implements SweepBatchRule {
    @Override
    public List<String> check(SweepBatch item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSource()))) {
            return new ArrayList<>(List.of(String.format("source %s is below minimum", item.getSource())));
        }
        return new ArrayList<>();
    }
}
