package com.acme.finance.taxops.filing.filingclaim;

import java.util.ArrayList;
import java.util.List;

public record FilingDraftRequiredSummaryRule(String message) implements FilingDraftRule {
    @Override
    public List<String> check(FilingDraft item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
