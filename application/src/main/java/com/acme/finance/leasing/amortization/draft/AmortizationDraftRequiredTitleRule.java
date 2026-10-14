package com.acme.finance.leasing.amortization.draft;

import java.util.ArrayList;
import java.util.List;

public record AmortizationDraftRequiredTitleRule(String message) implements AmortizationDraftRule {
    @Override
    public List<String> check(AmortizationDraft item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
