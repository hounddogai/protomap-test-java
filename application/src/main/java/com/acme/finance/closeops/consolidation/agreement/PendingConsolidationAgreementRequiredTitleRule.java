package com.acme.finance.closeops.consolidation.agreement;

import java.util.ArrayList;
import java.util.List;

public record PendingConsolidationAgreementRequiredTitleRule(
        String message) implements PendingConsolidationAgreementRule {
    @Override
    public List<String> check(PendingConsolidationAgreement item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
