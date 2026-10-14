package com.acme.finance.closeops.consolidation.quota;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationSummaryArchivedGuardRule(double limit) implements ConsolidationSummaryRule {
    @Override
    public List<String> check(ConsolidationSummary item) {
        if (item.isArchived() && item.getMargin() > limit) {
            return new ArrayList<>(List.of(
                    String.format("margin %s exceeds %s while archived", item.getMargin(), limit)));
        }
        return new ArrayList<>();
    }
}
