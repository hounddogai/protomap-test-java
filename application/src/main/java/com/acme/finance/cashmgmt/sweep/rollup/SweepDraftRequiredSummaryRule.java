package com.acme.finance.cashmgmt.sweep.rollup;

import java.util.ArrayList;
import java.util.List;

public record SweepDraftRequiredSummaryRule(String message) implements SweepDraftRule {
    @Override
    public List<String> check(SweepDraft item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
