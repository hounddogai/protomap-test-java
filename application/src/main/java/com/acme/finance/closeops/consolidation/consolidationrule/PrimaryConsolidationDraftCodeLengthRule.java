package com.acme.finance.closeops.consolidation.consolidationrule;

import java.util.ArrayList;
import java.util.List;

public record PrimaryConsolidationDraftCodeLengthRule(int maxLength) implements PrimaryConsolidationDraftRule {
    @Override
    public List<String> check(PrimaryConsolidationDraft item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
