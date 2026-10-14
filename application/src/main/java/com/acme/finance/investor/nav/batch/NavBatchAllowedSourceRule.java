package com.acme.finance.investor.nav.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record NavBatchAllowedSourceRule(List<String> allowed) implements NavBatchRule {
    @Override
    public List<String> check(NavBatch item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSource()))) {
            return new ArrayList<>(List.of(String.format("source %s is above maximum", item.getSource())));
        }
        return new ArrayList<>();
    }
}
