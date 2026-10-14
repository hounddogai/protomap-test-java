package com.acme.finance.credit.covenant.audit;

import java.util.ArrayList;
import java.util.List;

public record CovenantDraftRequiredLocaleRule(String message) implements CovenantDraftRule {
    @Override
    public List<String> check(CovenantDraft item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
