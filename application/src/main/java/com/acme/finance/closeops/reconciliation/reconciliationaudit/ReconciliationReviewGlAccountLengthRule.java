package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationReviewGlAccountLengthRule(int maxLength) implements ReconciliationReviewRule {
    @Override
    public List<String> check(ReconciliationReview item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
