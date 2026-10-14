package com.acme.finance.closeops.consolidation.target;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationAgreementCategoryLengthRule(int maxLength) implements ConsolidationAgreementRule {
    @Override
    public List<String> check(ConsolidationAgreement item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
