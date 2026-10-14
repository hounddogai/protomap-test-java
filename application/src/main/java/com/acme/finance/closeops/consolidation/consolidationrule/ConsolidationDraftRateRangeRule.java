package com.acme.finance.closeops.consolidation.consolidationrule;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationDraftRateRangeRule(double min, double max) implements ConsolidationDraftRule {
    @Override
    public List<String> check(ConsolidationDraft item) {
        double value = item.getRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
