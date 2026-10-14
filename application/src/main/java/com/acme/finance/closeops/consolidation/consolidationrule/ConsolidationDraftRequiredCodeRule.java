package com.acme.finance.closeops.consolidation.consolidationrule;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationDraftRequiredCodeRule(String message) implements ConsolidationDraftRule {
    @Override
    public List<String> check(ConsolidationDraft item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
