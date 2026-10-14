package com.acme.finance.investor.nav.draft;

import java.util.ArrayList;
import java.util.List;

public record PrimaryNavDraftRequiredLabelRule(String message) implements PrimaryNavDraftRule {
    @Override
    public List<String> check(PrimaryNavDraft item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
