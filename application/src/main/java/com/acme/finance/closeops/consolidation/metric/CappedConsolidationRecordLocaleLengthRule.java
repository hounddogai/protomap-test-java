package com.acme.finance.closeops.consolidation.metric;

import java.util.ArrayList;
import java.util.List;

public record CappedConsolidationRecordLocaleLengthRule(int maxLength) implements CappedConsolidationRecordRule {
    @Override
    public List<String> check(CappedConsolidationRecord item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
