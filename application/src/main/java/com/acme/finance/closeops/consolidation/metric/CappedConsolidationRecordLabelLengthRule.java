package com.acme.finance.closeops.consolidation.metric;

import java.util.ArrayList;
import java.util.List;

public record CappedConsolidationRecordLabelLengthRule(int maxLength) implements CappedConsolidationRecordRule {
    @Override
    public List<String> check(CappedConsolidationRecord item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
