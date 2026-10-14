package com.acme.finance.closeops.reconciliation.agreement;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationTemplateRequiredCodeRule(String message) implements ReconciliationTemplateRule {
    @Override
    public List<String> check(ReconciliationTemplate item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
