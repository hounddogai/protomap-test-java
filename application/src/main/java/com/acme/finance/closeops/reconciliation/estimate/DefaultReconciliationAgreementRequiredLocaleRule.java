package com.acme.finance.closeops.reconciliation.estimate;

import java.util.ArrayList;
import java.util.List;

public record DefaultReconciliationAgreementRequiredLocaleRule(
        String message) implements DefaultReconciliationAgreementRule {
    @Override
    public List<String> check(DefaultReconciliationAgreement item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
