package com.acme.finance.closeops.consolidation.metric;

import java.util.ArrayList;
import java.util.List;

public record CappedConsolidationRecordRequiredLabelRule(String message) implements CappedConsolidationRecordRule {
    @Override
    public List<String> check(CappedConsolidationRecord item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
