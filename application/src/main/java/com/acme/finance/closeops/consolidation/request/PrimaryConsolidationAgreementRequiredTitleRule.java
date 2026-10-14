package com.acme.finance.closeops.consolidation.request;

import java.util.ArrayList;
import java.util.List;

public record PrimaryConsolidationAgreementRequiredTitleRule(
        String message) implements PrimaryConsolidationAgreementRule {
    @Override
    public List<String> check(PrimaryConsolidationAgreement item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
