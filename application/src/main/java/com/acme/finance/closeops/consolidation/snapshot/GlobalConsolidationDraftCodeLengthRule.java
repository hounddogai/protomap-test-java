package com.acme.finance.closeops.consolidation.snapshot;

import java.util.ArrayList;
import java.util.List;

public record GlobalConsolidationDraftCodeLengthRule(int maxLength) implements GlobalConsolidationDraftRule {
    @Override
    public List<String> check(GlobalConsolidationDraft item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
