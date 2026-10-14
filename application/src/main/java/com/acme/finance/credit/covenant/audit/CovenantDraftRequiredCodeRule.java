package com.acme.finance.credit.covenant.audit;

import java.util.ArrayList;
import java.util.List;

public record CovenantDraftRequiredCodeRule(String message) implements CovenantDraftRule {
    @Override
    public List<String> check(CovenantDraft item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
