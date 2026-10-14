package com.acme.finance.closeops.consolidation.target;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationAgreementRequiredCategoryRule(String message) implements ConsolidationAgreementRule {
    @Override
    public List<String> check(ConsolidationAgreement item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
