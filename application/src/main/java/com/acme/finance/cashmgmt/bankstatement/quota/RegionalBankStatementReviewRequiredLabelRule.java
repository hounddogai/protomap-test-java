package com.acme.finance.cashmgmt.bankstatement.quota;

import java.util.ArrayList;
import java.util.List;

public record RegionalBankStatementReviewRequiredLabelRule(String message) implements RegionalBankStatementReviewRule {
    @Override
    public List<String> check(RegionalBankStatementReview item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
