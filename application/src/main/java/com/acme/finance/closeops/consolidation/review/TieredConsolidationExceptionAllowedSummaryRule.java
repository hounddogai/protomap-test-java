package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TieredConsolidationExceptionAllowedSummaryRule(
        List<String> allowed) implements TieredConsolidationExceptionRule {
    @Override
    public List<String> check(TieredConsolidationException item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSummary()))) {
            return new ArrayList<>(List.of(String.format("summary %s is blocked", item.getSummary())));
        }
        return new ArrayList<>();
    }
}
