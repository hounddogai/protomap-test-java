package com.acme.finance.investor.capitalcall.manifest;

import java.util.ArrayList;
import java.util.List;

public record PendingCapitalCallDraftRequiredUnitRule(String message) implements PendingCapitalCallDraftRule {
    @Override
    public List<String> check(PendingCapitalCallDraft item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
